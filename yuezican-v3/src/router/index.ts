import { createRouter, createWebHistory } from 'vue-router'
import type { RouteRecordRaw } from 'vue-router'

const routes: RouteRecordRaw[] = [
  {
    path: '/',
    redirect: '/meal'
  },
  {
    path: '/meal',
    name: 'Meal',
    component: () => import('@/views/Meal/index.vue')
  }
  ,
  {
    path: '/meal/week',
    name: 'MealWeek',
    component: () => import('@/views/Meal/Week.vue')
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
