<template>
  <div class=" container mx-auto">
  <el-card class="compact-card">
      <!-- banner image matching 第一周 design -->

      <div class="flex items-center justify-between mb-4">
        <h2 class="text-xl font-semibold w-28 ">
          <el-select  v-model="store.selectedWeek" size="small" placeholder="选择周" @change="onWeekChange">
          <el-option v-for="n in 6" :key="n" :label="`第${n}周月子餐`" :value="n" />
          </el-select>
        </h2>
        <div class="flex items-center gap-2">
      <div class="ml-4 flex flex-col md:flex-row md:items-center gap-2">
        <div class="text-lg text-white">
                <div v-if="effectLoading" class="text-gray-500">加载效果…</div>
                <div v-else-if="effectError" class="text-red-500 text-sm">{{ effectError }}</div>
                <div v-else-if="effect" class="font-medium">{{ effect.effectName }}</div>
                <div v-else class="text-gray-500">无效果信息</div>
                <div v-if="effect && effect.description" class="text-xs text-white">{{ effect.description }}</div>
              </div>
            </div>
          </div>
      </div>

      <div v-if="loading" class="text-center py-12">加载中…</div>
      <div v-else-if="error" class="text-center py-12 text-red-600">{{ error }}</div>

  <!-- Mobile: stacked cards -->
  <div v-if="!loading && !error" class="md:hidden">
        <div class="flex flex-col gap-3">
          <div v-for="(day, idx) in week" :key="idx" class="border rounded p-3 bg-white shadow-sm">
            <div class="text-lg font-semibold mb-2 text-green-600">{{ day.day }}</div>
            <div class="grid grid-cols-2 gap-2">
              <div>
                <div class="text-sm font-medium text-green-600 ">早餐</div>
                <div class="flex flex-col mt-1 gap-1">
                  <div v-for="(d, i) in (day.breakfast || [])" :key="`m-breakfast-${i}`" class="px-2 py-1 bg-gray-50 rounded shadow-sm text-sm flex items-center justify-between">
                    <div class="w-1/2">
                      <div class="font-medium">{{ d.name }}</div>
                      <div class="text-xs text-gray-500">{{ d.note || '' }}</div>
                    </div>
                    <div class="w-1/2 ml-2 flex items-center justify-end gap-1">
                      <el-button type="text" size="small" @click="editDish(day, 'breakfast', i)"><el-icon><edit /></el-icon></el-button>
                      <el-button type="text" size="small" @click="deleteDish(day, 'breakfast', i)"><el-icon><delete-icon /></el-icon></el-button>
                    </div>
                  </div>
                  <div class="mt-2">
                    <el-button size="small" type="primary" plain @click="addDishToMeal(day, 'breakfast')">+ 添加</el-button>
                  </div>
                </div>
              </div>
              <div>
                <div class="text-sm font-medium text-green-600">午餐</div>
                <div class="flex flex-col mt-1 gap-1">
                  <div v-for="(d, i) in (day.lunch || [])" :key="`m-lunch-${i}`" class="px-2 py-1 bg-gray-50 rounded shadow-sm text-sm flex items-center justify-between">
                    <div class="w-1/2">
                      <div class="font-medium">{{ d.name }}</div>
                      <div class="text-xs text-gray-500">{{ d.note || '' }}</div>
                    </div>
                    <div class="w-1/2 ml-2 flex items-center justify-end gap-1">
                      <el-button type="text" size="small" @click="editDish(day, 'lunch', i)"><el-icon><edit /></el-icon></el-button>
                      <el-button type="text" size="small" @click="deleteDish(day, 'lunch', i)"><el-icon><delete-icon /></el-icon></el-button>
                    </div>
                  </div>
                  <div class="mt-2">
                    <el-button size="small" type="primary" plain @click="addDishToMeal(day, 'lunch')">+ 添加</el-button>
                  </div>
                </div>
              </div>
              <div>
                <div class="text-sm font-medium text-green-600">加餐</div>
                <div class="flex flex-col mt-1 gap-1">
                  <div v-for="(d, i) in (day.snack || [])" :key="`m-snack-${i}`" class="px-2 py-1 bg-gray-50 rounded shadow-sm text-sm flex items-center justify-between">
                    <div class="w-1/2">
                      <div class="font-medium">{{ d.name }}</div>
                      <div class="text-xs text-gray-500">{{ d.note || '' }}</div>
                    </div>
                    <div class="w-1/2 ml-2 flex items-center justify-end gap-1">
                      <el-button type="text" size="small" @click="editDish(day, 'snack', i)"><el-icon><edit /></el-icon></el-button>
                      <el-button type="text" size="small" @click="deleteDish(day, 'snack', i)"><el-icon><delete-icon /></el-icon></el-button>
                    </div>
                  </div>
                  <div class="mt-2">
                    <el-button size="small" type="primary" plain @click="addDishToMeal(day, 'snack')">+ 添加</el-button>
                  </div>
                </div>
              </div>
              <div>
                <div class="text-sm font-medium text-green-600">晚餐</div>
                <div class="flex flex-col mt-1 ">
                  <div v-for="(d, i) in (day.dinner || [])" :key="`m-dinner-${i}`" class="px-2 py-1 bg-gray-50 rounded shadow-sm text-sm flex items-center justify-between">
                    <div class="w-1/2">
                      <div class="font-medium">{{ d.name }}</div>
                      <div class="text-xs text-gray-500">{{ d.note || '' }}</div>
                    </div>
                    <div class="w-1/2 ml-2 flex items-center justify-end gap-1">
                      <el-button type="text" size="small" @click="editDish(day, 'dinner', i)"><el-icon><edit /></el-icon></el-button>
                      <el-button type="text" size="small" @click="deleteDish(day, 'dinner', i)"><el-icon><delete-icon /></el-icon></el-button>
                    </div>
                  </div>
                  <div class="mt-2">
                    <el-button size="small" type="primary" plain @click="addDishToMeal(day, 'dinner')">+ 添加</el-button>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

  <!-- Desktop: table -->
  <div v-if="!loading && !error" class="hidden md:block overflow-x-auto">
        <table class="min-w-full border-collapse">
          <thead>
            <tr class="bg-gray-100">
              <th class="border px-3 py-2 text-left text-green-600">天数</th>
              <th class="border px-3 py-2 text-left text-green-600">早餐</th>
              <th class="border px-3 py-2 text-left text-green-600">午餐</th>
              <th class="border px-3 py-2 text-left text-green-600">加餐</th>
              <th class="border px-3 py-2 text-left text-green-600">晚餐</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="(day, idx) in week" :key="idx" class="bg-white">
              <td class="border align-top px-3 py-2 w-28 font-semibold">{{ day.day }}</td>
              <td class="border align-top px-3 py-2">
                <div class="flex flex-col gap-2">
                  <div v-for="(d, i) in (day.breakfast || [])" :key="`breakfast-${i}`" class="px-2 py-1 bg-gray-50 rounded shadow-sm text-sm flex items-center justify-between">
                    <div>
                      <div class="font-medium">{{ d.name }}</div>
                      <div class="text-xs text-gray-500">{{ d.note || '' }}</div>
                    </div>
                    <div class="ml-2 flex items-center gap-1">
                      <el-button type="text" size="small" @click="editDish(day, 'breakfast', i)"><el-icon><edit /></el-icon></el-button>
                      <el-button type="text" size="small" @click="deleteDish(day, 'breakfast', i)"><el-icon><delete-icon /></el-icon></el-button>
                    </div>
                  </div>
                  <div class="pt-2">
                    <el-button size="small" type="primary" plain @click="addDishToMeal(day, 'breakfast')">+ 添加</el-button>
                  </div>
                </div>
              </td>
              <td class="border align-top px-3 py-2">
                <div class="flex flex-col gap-2">
                  <div v-for="(d, i) in (day.lunch || [])" :key="`lunch-${i}`" class="px-2 py-1 bg-gray-50 rounded shadow-sm text-sm flex items-center justify-between">
                    <div>
                      <div class="font-medium">{{ d.name }}</div>
                      <div class="text-xs text-gray-500">{{ d.note || '' }}</div>
                    </div>
                    <div class="ml-2 flex items-center gap-1">
                      <el-button type="text" size="small" @click="editDish(day, 'lunch', i)"><el-icon><edit /></el-icon></el-button>
                      <el-button type="text" size="small" @click="deleteDish(day, 'lunch', i)"><el-icon><delete-icon /></el-icon></el-button>
                    </div>
                  </div>
                  <div class="pt-2">
                    <el-button size="small" type="primary" plain @click="addDishToMeal(day, 'lunch')">+ 添加</el-button>
                  </div>
                </div>
              </td>
              <td class="border align-top px-3 py-2">
                <div class="flex flex-col gap-2">
                  <div v-for="(d, i) in (day.snack || [])" :key="`snack-${i}`" class="px-2 py-1 bg-gray-50 rounded shadow-sm text-sm flex items-center justify-between">
                    <div>
                      <div class="font-medium">{{ d.name }}</div>
                      <div class="text-xs text-gray-500">{{ d.note || '' }}</div>
                    </div>
                    <div class="ml-2 flex items-center gap-1">
                      <el-button type="text" size="small" @click="editDish(day, 'snack', i)"><el-icon><edit /></el-icon></el-button>
                      <el-button type="text" size="small" @click="deleteDish(day, 'snack', i)"><el-icon><delete-icon /></el-icon></el-button>
                    </div>
                  </div>
                  <div class="pt-2">
                    <el-button size="small" type="primary" plain @click="addDishToMeal(day, 'snack')">+ 添加</el-button>
                  </div>
                </div>
              </td>
              <td class="border align-top px-3 py-2">
                <div class="flex flex-col gap-2">
                  <div v-for="(d, i) in (day.dinner || [])" :key="`dinner-${i}`" class="px-2 py-1 bg-gray-50 rounded shadow-sm text-sm flex items-center justify-between">
                    <div>
                      <div class="font-medium">{{ d.name }}</div>
                      <div class="text-xs text-gray-500">{{ d.note || '' }}</div>
                    </div>
                    <div class="ml-2 flex items-center gap-1">
                      <el-button type="text" size="small" @click="editDish(day, 'dinner', i)"><el-icon><edit /></el-icon></el-button>
                      <el-button type="text" size="small" @click="deleteDish(day, 'dinner', i)"><el-icon><delete-icon /></el-icon></el-button>
                    </div>
                  </div>
                  <div class="pt-2">
                    <el-button size="small" type="primary" plain @click="addDishToMeal(day, 'dinner')">+ 添加</el-button>
                  </div>
                </div>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue'
import { useMealStore } from '@/stores/meal'
import { Edit, Delete } from '@element-plus/icons-vue'
import { ElMessageBox, ElMessage } from 'element-plus'

// expose icons to template
const edit = Edit
const deleteIcon = Delete

type Dish = { name: string; note?: string }

// use a permissive type so template can index by dynamic keys
const week = ref<any[]>([])
const store = useMealStore()
const loading = ref(true)
const error = ref<string | null>(null)
// effect state for header
const effect = ref<any | null>(null)
const effectLoading = ref(false)
const effectError = ref<string | null>(null)

const auto = ref(false)
let timer: number | null = null

const sections = [
  { key: 'breakfast', label: '早餐', short: '早' },
  { key: 'lunch', label: '午餐', short: '午' },
  { key: 'snack', label: '加餐', short: '点' },
  { key: 'dinner', label: '晚餐', short: '晚' }
]

async function fetchWeek() {
  loading.value = true
  error.value = null
  try {
  const weekVal = (store.selectedWeek as unknown as number) ?? null
  const url = weekVal ? `/api/menu/week?week=${weekVal}` : '/api/menu/week'
    const res = await fetch(url)
    if (!res.ok) throw new Error(`请求失败 ${res.status}`)
    const meals = await res.json() // expect array of Meal rows
    console.log('fetched meal rows', meals)

    // Build 7x4 structure client-side
    const mealTimeKey: Record<number, string> = { 1: 'breakfast', 2: 'lunch', 3: 'snack', 4: 'dinner' }
    // prepare empty days
    const days: any[] = []
    for (let d = 1; d <= 7; d++) {
      days.push({ day: `第${d}天`, breakfast: [], lunch: [], snack: [], dinner: [] })
    }

    // map of dishId -> name from store (avoid extra requests)
    const dishMap = new Map<number, string>(store.dishes.map((dd: any) => [dd.id, dd.name]))

    for (const m of meals) {
      const d = Number(m.day)
      const mt = Number(m.mealTimeId)
      if (!d || !mt || d < 1 || d > 7) continue
      const key = mealTimeKey[mt]
      if (!key) continue
      const name = dishMap.get(Number(m.dishId)) || ''
      const dto = { meal_id: m.mealId || m.meal_id, id: m.dishId, name, note: null }
      const dayObj = days[d - 1]
      if (dayObj) dayObj[key].push(dto)
    }

    week.value = days

    // determine week's effect_id (assume all meals for the week share the same effect_id)
    try {
      const ids = new Set<number>()
      for (const m of meals) {
        if (m.effectId || m.effect_id) ids.add(Number(m.effectId ?? m.effect_id))
      }
      const first = ids.values().next()
      if (!first.done) {
        const effId = first.value
        await fetchEffect(effId)
      } else {
        effect.value = null
      }
    } catch (e) {
      effect.value = null
    }
  } catch (err: any) {
    error.value = err?.message || '未知错误'
  } finally {
    loading.value = false
  }
}

async function fetchEffect(effectId: number | string | null) {
  effect.value = null
  effectError.value = null
  if (!effectId) return
  effectLoading.value = true
  try {
    // try several possible endpoints gracefully
    const tryUrls = [`/api/effect/${effectId}`, `/api/effect?id=${effectId}`, `/api/effects`, `/api/effect`]
    let data: any = null
    for (const u of tryUrls) {
      try {
        const r = await fetch(u)
        if (!r.ok) continue
        const j = await r.json()
        // endpoint may return single object or array
        if (Array.isArray(j)) {
          data = j.find((x: any) => Number(x.effectId ?? x.effect_id) === Number(effectId)) || null
        } else {
          // single object
          data = j
        }
        if (data) break
      } catch (_) {
        // ignore and try next
      }
    }
    if (!data) {
      effectError.value = '无效的 effect' 
      effect.value = null
    } else {
      // normalize keys
      effect.value = { effectId: data.effectId ?? data.effect_id, effectName: data.effectName ?? data.effect_name ?? data.name, description: data.description ?? data.desc ?? data.detail }
    }
  } catch (e: any) {
    effectError.value = e?.message || '获取effect失败'
    effect.value = null
  } finally {
    effectLoading.value = false
  }
}

function startAuto() {
  stopAuto()
  timer = window.setInterval(fetchWeek, 5000)
}

function stopAuto() {
  if (timer) {
    clearInterval(timer)
    timer = null
  }
}

function toggleAuto() {
  auto.value = !auto.value
  if (auto.value) startAuto()
  else stopAuto()
}

onMounted(() => {
  fetchWeek()
})

onUnmounted(() => {
  stopAuto()
})

function loadWeek6() {
  // set selected week and fetch from backend so data comes from the real DB
  store.setSelectedWeek(6)
  // fetchWeek uses store.selectedWeek to build the query param
  fetchWeek()
}

function onWeekChange(val: number) {
  // if user selected week 6, load preset; otherwise attempt to fetch from backend
  store.setSelectedWeek(val)
  if (val === 6) loadWeek6()
  else {
    // backend may support query param ?week=n — fetch that week
    fetchWeek()
  }
}

async function editDish(day: any, section: string, index: number) {
  const item = (day[section] || [])[index]
  if (!item) return
  // prompt the user and then persist via API (create or update)
  try {
    const { value } = await ElMessageBox.prompt('编辑菜名', '编辑', {
      inputValue: item.name,
      confirmButtonText: '保存',
      cancelButtonText: '取消'
    })
    const newName = value && String(value).trim()
    if (!newName) return
    // If item has an id, update it. Otherwise create a new dish, update the item with returned id.
    if (item.id) {
      try {
        const res = await fetch(`/api/dishes/${item.id}`, { method: 'PUT', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ id: item.id, name: newName, note: item.note }) })
        if (!res.ok) throw new Error('保存失败')
        const json = await res.json()
        item.name = json.name || newName
        ElMessage({ message: '已保存', type: 'success' })
      } catch (e) {
        ElMessage({ message: '保存失败', type: 'error' })
      }
    } else {
      // create new dish via POST and attach returned id so future edits/deletes persist
      try {
        const res = await fetch('/api/dishes', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ name: newName, note: item.note }) })
        if (!res.ok) throw new Error('创建失败')
        const json = await res.json()
        // update local item with returned id and name
        item.id = json.id
        item.name = json.name || newName
        ElMessage({ message: '已保存到服务器', type: 'success' })
      } catch (e) {
        // fallback: still update locally
        item.name = newName
        ElMessage({ message: '创建失败，已本地保存', type: 'warning' })
      }
    }
  } catch (_) {
    // user cancelled or prompt failed
  }
}

async function deleteDish(day: any, section: string, index: number) {
  console.log('deleteDish', day, section, index)
  const item = (day[section] || [])[index]
  if (!item) return
  try {
    console.log('deleting', item)
    await ElMessageBox.confirm(`确认删除：${item.name} ?`, '删除', { confirmButtonText: '删除', cancelButtonText: '取消', type: 'warning' })
    if (item.meal_id) {
      // delete the meal schedule row by meal_id
      const res = await fetch(`/api/meal/${item.meal_id}`, { method: 'DELETE' })
      if (!res.ok) throw new Error('删除失败')
      day[section].splice(index, 1)
      ElMessage({ message: '已删除排期', type: 'success' })
    } else if (item.id) {
      // fallback: delete dish itself
      const res = await fetch(`/api/dishes/${item.id}`, { method: 'DELETE' })
      if (!res.ok) throw new Error('删除失败')
      day[section].splice(index, 1)
      ElMessage({ message: '已删除', type: 'success' })
    } else {
      day[section].splice(index, 1)
      ElMessage({ message: '本地已删除', type: 'success' })
    }
  } catch (e) {
    // cancel or error
  }
}

async function addDishToMeal(day: any, section: string) {
  // determine day index and meal_time_id from section
  const dayLabel: string = day.day || '' // "第1天"
  const dayMatch = dayLabel.match(/第(\d+)天/)
  const dayNum = dayMatch ? Number(dayMatch[1]) : null
  const mealTimeMap: Record<string, number> = { breakfast: 1, lunch: 2, snack: 3, dinner: 4 }
  const mealTimeId = mealTimeMap[section]
  if (!dayNum || !mealTimeId) {
    ElMessage({ message: '无法识别日期或餐时', type: 'error' })
    return
  }

  try {
    const { value } = await ElMessageBox.prompt('输入菜名', '添加菜品', {
      inputPlaceholder: '例如 小米粥',
      confirmButtonText: '添加',
      cancelButtonText: '取消'
    })
    const name = value && String(value).trim()
    if (!name) return

    // create dish first
    const resDish = await fetch('/api/dishes', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ name }) })
    if (!resDish.ok) throw new Error('创建菜品失败')
    const dishJson = await resDish.json()
    const dishId = dishJson.id

    // create meal row
  const payload = { week: ((store.selectedWeek as unknown as number) || null), day: dayNum, effectId: 1, mealTimeId: mealTimeId, dishId }
    const resMeal = await fetch('/api/meal', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(payload) })
    if (!resMeal.ok) throw new Error('创建排期失败')
    const mealJson = await resMeal.json()

    // push to UI
    if (!day[section]) day[section] = []
    day[section].push({ meal_id: mealJson.mealId || mealJson.meal_id, id: dishId, name: dishJson.name, note: null })
    ElMessage({ message: '已添加', type: 'success' })
  } catch (e: any) {
    ElMessage({ message: e?.message || '添加失败', type: 'error' })
  }
}
</script>

<style scoped>
.grid > div { min-height: 200px }
.grid > div {
  border: 1px solid rgba(0,0,0,0.06);
  padding: 0.5rem;
  border-radius: 0.375rem; /* rounded-md */
  background: #fff;
}
</style>

<style scoped>
.compact-card :deep(.el-card__body) {
  padding: 4px !important;
  background: #0ccf02;
}
</style>
