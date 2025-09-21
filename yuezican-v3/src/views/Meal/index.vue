<template>
  <div class="container mx-auto px-4 py-6">
    <div class="flex items-center justify-between mb-4">
      <h1 class="text-2xl font-bold">月子点餐系统</h1>
    </div>

    <div>
      <meal-list :dishes="dishes" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { useMealStore } from '@/stores/meal'
import MealList from '@/components/MealList.vue'

const store = useMealStore()
const dishes = store.dishes
</script>
