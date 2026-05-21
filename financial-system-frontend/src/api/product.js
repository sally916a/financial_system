import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8080/api',
})
// 查詢產品列表
export const GET_PRODUCTS = () => {
  return api.get('/products')
}

// 新增產品
export const CREATE_PRODUCT = (data) => {
  return api.post('/products', data)
}

// 編輯產品
export const UPDATE_PRODUCT = (no, data) => {
  return api.put(`/products/${no}`, data)
}

// 刪除產品
export const DELETE_PRODUCT = (no) => {
  return api.delete(`/products/${no}`)
}
