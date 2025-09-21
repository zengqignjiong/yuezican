<template>
  <div>
    <div class="grid gap-3">
      <div v-for="d in dishes" :key="d.id" class="bg-white p-3 rounded shadow">
        <div>
          <h3 class="font-medium">{{ d.name }}</h3>
          <div class="text-sm text-gray-500">类别: {{ d.effectId }} <span v-if="d.note">· {{ d.note }}</span></div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import type { PropType } from 'vue'
const props = defineProps({ dishes: { type: Array as PropType<any[]>, required: true } })
</script>
