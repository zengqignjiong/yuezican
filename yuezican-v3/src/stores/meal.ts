import { defineStore } from 'pinia'
import { ref } from 'vue'
import { MealApi } from '@/api/weeks'

export interface Dish {
  id: number
  name: string
  price: number
  note?: string
}

export const useMealStore = defineStore('meal', () => {
  const dishes = ref<Dish[]>([])
  const cart = ref<Record<number, number>>({})
  // persist selected week across reloads
  const selectedWeek = ref<number | null>(null)
  // initialize from localStorage
  try {
    const stored = localStorage.getItem('yuezican.selectedWeek')
    if (stored) {
      const n = Number(stored)
      if (!Number.isNaN(n)) selectedWeek.value = n
    }
  } catch (e) {
    // ignore
  }

  // load initial data from backend
  ;(async () => {
    const list = await MealApi.load()
    // MealApi.load maps backend fields to {id,name,price}
    dishes.value = list
  })()

  async function addDish(payload: Omit<Dish, 'id'>) {
    const created = await MealApi.create(payload as any)
    // backend should return created entity with id
    dishes.value.push({ id: created.id, name: created.name, price: created.price ?? 0, note: created.note })
    return created
  }

  async function updateDish(id: number, payload: Partial<Dish>) {
    const updated = await MealApi.update(id, payload)
    const idx = dishes.value.findIndex(d => d.id === id)
    if (idx >= 0) dishes.value[idx] = { ...dishes.value[idx], ...updated }
    return updated
  }

  async function removeDish(id: number) {
    await MealApi.remove(id)
    dishes.value = dishes.value.filter(d => d.id !== id)
    delete cart.value[id]
  }

  function addToCart(id: number, qty = 1) {
    cart.value[id] = (cart.value[id] || 0) + qty
  }

  function updateCart(id: number, qty: number) {
    if (qty <= 0) delete cart.value[id]
    else cart.value[id] = qty
  }

  function clearCart() { cart.value = {} }

  function setSelectedWeek(n: number | null) {
    selectedWeek.value = n
    try {
      if (n == null) localStorage.removeItem('yuezican.selectedWeek')
      else localStorage.setItem('yuezican.selectedWeek', String(n))
    } catch (e) {}
  }

  return { dishes, cart, selectedWeek, setSelectedWeek, addDish, updateDish, removeDish, addToCart, updateCart, clearCart }
})
