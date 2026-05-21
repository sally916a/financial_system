import { ref, computed } from 'vue'
import { defineStore } from 'pinia'
import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8080/api',
})
// 查詢喜好產品列表
export const GET_LIKE_LISTS = () => {
  return api.get('/likes')
}

// 新增喜好產品
export const CREATE_LIKE_LIST = (data) => {
  return api.post('/likes', data)
}

// 編輯喜好產品
export const UPDATE_LIKE_LIST = (sn, data) => {
  return api.put(`/likes/${sn}`, data)
}

// 刪除喜好產品
export const DELETE_LIKE_LIST = (sn) => {
  return api.delete(`/likes/${sn}`)
}
