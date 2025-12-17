import { ref } from 'vue'
import { getUserId as getStoredUserId, setUserId as storeUserId } from '../api'

export const currentUserId = ref(getStoredUserId())

export function loginUser(id) {
  storeUserId(id)
  currentUserId.value = id
}

export function logoutUser() {
  localStorage.removeItem('userId')
  currentUserId.value = null
}

export function isLoggedIn() {
  return !!currentUserId.value
}


