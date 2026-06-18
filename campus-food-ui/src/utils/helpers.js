export const CANTEENS = {
  qimei: { label: '器美食堂', type: 'danger', class: 'canteen-qimei', desc: '教学楼旁 · 经典川味 · 麻辣鲜香' },
  lingya: { label: '令雅食堂', type: 'primary', class: 'canteen-lingya', desc: '宿舍区旁 · 各地风味 · 家常味道' },
  pinzhang: { label: '品正食堂', type: 'success', class: 'canteen-pinzhang', desc: '图书馆旁 · 精品小炒 · 清淡养生' }
}

export function getCanteenMeta(canteen) {
  if (canteen === '器美食堂') return CANTEENS.qimei
  if (canteen === '令雅食堂') return CANTEENS.lingya
  if (canteen === '品正食堂') return CANTEENS.pinzhang
  return { label: canteen, type: 'info', class: '', desc: '' }
}

export function getCanteenType(canteen) {
  return getCanteenMeta(canteen).type
}

export function getCanteenClass(canteen) {
  return getCanteenMeta(canteen).class
}

export function getCanteenDesc(canteen) {
  return getCanteenMeta(canteen).desc
}

export function formatTime(time) {
  if (!time) return ''
  const d = new Date(time)
  const year = d.getFullYear()
  const month = String(d.getMonth() + 1).padStart(2, '0')
  const day = String(d.getDate()).padStart(2, '0')
  const hour = String(d.getHours()).padStart(2, '0')
  const minute = String(d.getMinutes()).padStart(2, '0')
  return `${year}-${month}-${day} ${hour}:${minute}`
}

export function formatDate(time) {
  if (!time) return ''
  return new Date(time).toLocaleDateString('zh-CN')
}
