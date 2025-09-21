<template>
  <el-dialog :title="initial?.id ? '编辑菜品' : '新增菜品'" :visible.sync="visible">
    <el-form :model="form" :rules="rules" ref="formRef">
      <el-form-item label="名称" prop="name">
        <el-input v-model="form.name" />
      </el-form-item>
      <el-form-item label="价格" prop="price">
        <el-input-number v-model="form.price" :min="0" />
      </el-form-item>
      <el-form-item label="备注" prop="note">
        <el-input v-model="form.note" />
      </el-form-item>
    </el-form>

    <template #footer>
      <el-button @click="visible = false">取消</el-button>
      <el-button type="primary" @click="save">保存</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import type { PropType } from 'vue'
import type { Dish } from '@/stores/meal'

const props = defineProps({
  visible: { type: Boolean as PropType<boolean>, default: false },
  initial: { type: Object as PropType<Dish | null>, default: null }
})
const emit = defineEmits(['update:visible', 'save'])

const visible = ref(props.visible)
const formRef = ref()
const form = ref<any>({ name: '', price: 0, note: '' })

const rules = {
  name: [{ required: true, message: '请输入名称', trigger: 'blur' }],
  price: [{ required: true, message: '请输入价格', trigger: 'change' }]
}

watch(() => props.visible, v => visible.value = v)
watch(() => visible.value, v => emit('update:visible', v))
watch(() => props.initial, v => {
  if (v) form.value = { ...v }
  else form.value = { name: '', price: 0, note: '' }
})

function save() {
  // validate simple
  if (!form.value.name || form.value.price == null) return
  emit('save', form.value)
}
</script>
