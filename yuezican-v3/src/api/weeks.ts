export const MealApi = {
  async load() {
    try {
      const res = await fetch('/api/dishes')
      if (!res.ok) throw new Error('network')
      const data = await res.json()
  // map to frontend shape (id,name,price?,note) - backend dishes have id,name,note,effectId
  return data.map((d: any) => ({ id: d.id, name: d.name, price: d.price ?? 0, note: d.note }))
    } catch (e) {
      // fallback to empty
      return []
    }
  },
  async create(payload: { name: string; price?: number }) {
  const res = await fetch('/api/dishes', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(payload) })
  return await res.json()
  },
  async update(id: number, payload: any) {
    const res = await fetch(`/api/dishes/${id}`, { method: 'PUT', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(payload) })
    return await res.json()
  },
  async remove(id: number) {
    await fetch(`/api/dishes/${id}`, { method: 'DELETE' })
  }
}
