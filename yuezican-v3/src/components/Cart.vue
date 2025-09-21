<template>
  <div class="bg-white p-3 rounded shadow">
    <h3 class="font-medium mb-2">购物车</h3>
    <div v-if="items.length === 0" class="text-sm text-gray-500">购物车空</div>
    <div v-else class="space-y-2">
      <div v-for="it in items" :key="it.id" class="flex justify-between items-center">
        <div>
          <div class="font-medium">{{ it.name }}</div>
          <div class="text-sm text-gray-500">¥{{ it.price }}</div>
        </div>
        <div class="flex items-center space-x-2">
          <el-input-number v-model="local[it.id]" :min="0" @change="onChange(it.id)" />
        </div>
      </div>
      <div class="pt-2 border-t flex items-center justify-between">
        <div>合计：¥{{ total.toFixed(2) }}</div>
        <div>
          <el-button size="small" @click="$emit('checkout')">结算</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed, reactive, watch } from 'vue'
import type { PropType } from 'vue'
import type { Dish } from '@/stores/meal'

const props = defineProps({ dishes: { type: Array as PropType<Dish[]>, required: true }, cart: { type: Object as PropType<Record<number, number>>, required: true } })
const emit = defineEmits(['update', 'checkout'])

const local = reactive<Record<number, number>>({})

watch(() => props.cart, v => {
  Object.keys(local).forEach(k => delete local[+k])
  Object.entries(v).forEach(([k, qty]) => local[+k] = qty)
}, { immediate: true })

const items = computed(() => Object.entries(local).map(([id, qty]) => {
  const dish = props.dishes.find(d => d.id === Number(id))
  return { id: Number(id), qty, name: dish?.name || '', price: dish?.price || 0 }
}))

const total = computed(() => items.value.reduce((s, it) => s + it.price * it.qty, 0))

function onChange(id: number) {
  emit('update', id, local[id])
}
</script>
