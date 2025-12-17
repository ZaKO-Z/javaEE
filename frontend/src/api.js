import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8080/api'
})

export function setUserId(id) {
  localStorage.setItem('userId', id)
}

export function getUserId() {
  return localStorage.getItem('userId')
}

export const authApi = {
  login(data) {
    return api.post('/auth/login', data)
  },
  register(data) {
    return api.post('/auth/register', data)
  }
}

export const productApi = {
  list() {
    return api.get('/products')
  },
  miaosha(productId, userId) {
    return api.post(`/products/${productId}/miaosha`, null, {
      params: { userId }
    })
  }
}

export const cartApi = {
  list(userId) {
    return api.get('/cart', { params: { userId } })
  },
  increase(userId, productId) {
    return api.post('/cart/increase', null, { params: { userId, productId } })
  },
  decrease(userId, productId) {
    return api.post('/cart/decrease', null, { params: { userId, productId } })
  }
}

export const addressApi = {
  list(userId) {
    return api.get('/addresses', { params: { userId } })
  },
  add(userId, payload) {
    return api.post('/addresses', payload, { params: { userId } })
  },
  update(id, payload) {
    return api.put(`/addresses/${id}`, payload)
  }
}

export const orderApi = {
  create(userId, addressId) {
    return api.post('/orders', null, { params: { userId, addressId } })
  },
  list(userId) {
    return api.get('/orders', { params: { userId } })
  }
}

export const userApi = {
  changePassword(userId, payload) {
    return api.post(`/users/${userId}/password`, payload)
  }
}


