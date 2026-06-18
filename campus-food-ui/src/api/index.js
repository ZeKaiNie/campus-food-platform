import request from './request'

// 用户
export const login = (data) => request.post('/auth/login', data)
export const register = (data) => request.post('/auth/register', data)
export const getProfile = () => request.get('/user/profile')
export const updateProfile = (data) => request.put('/user/profile', data)
export const getMyPosts = () => request.get('/user/posts')

// 菜品
export const getDishList = (params) => request.get('/dishes', { params })
export const getDishDetail = (id) => request.get(`/dishes/${id}`)
export const createDish = (data) => request.post('/dishes', data)
export const updateDish = (id, data) => request.put(`/dishes/${id}`, data)
export const deleteDish = (id) => request.delete(`/dishes/${id}`)
export const toggleDishLike = (id, type) => request.post(`/dishes/${id}/vote`, { type })

// 心愿
export const getWishList = (params) => request.get('/wishes', { params })
export const createWish = (data) => request.post('/wishes', data)
export const toggleWishLike = (id) => request.post(`/wishes/${id}/like`)
export const deleteWish = (id) => request.delete(`/wishes/${id}`)

// 排行
export const getDishRanking = () => request.get('/ranking/dishes')
export const getWishRanking = () => request.get('/ranking/wishes')

// 上传
export const uploadImage = (file) => {
  const formData = new FormData()
  formData.append('file', file)
  return request.post('/upload', formData, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}
