<template>
  <div class="card" style="max-width: 400px; margin: 0 auto;">
    <h2>登录</h2>
    <div>
      <label>用户名</label>
      <input v-model="form.username" />
    </div>
    <div>
      <label>密码</label>
      <input v-model="form.password" type="password" />
    </div>
    <button @click="login">登录</button>
    <button style="margin-left: 8px;" @click="goRegister">没有账号？去注册</button>
    <p v-if="message">{{ message }}</p>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { authApi } from '../api'
import { loginUser } from '../store/auth'

const router = useRouter()
const form = reactive({
  username: 'alice',
  password: '123456'
})
const message = ref('')
let timer = null

function showMessage(text) {
  message.value = text
  if (timer) clearTimeout(timer)
  timer = setTimeout(() => {
    message.value = ''
  }, 3000)
}

async function login() {
  try {
    const { data } = await authApi.login({
      username: form.username,
      password: form.password
    })
    loginUser(data.id)
    showMessage('登录成功')
    router.push('/products')
  } catch (e) {
    showMessage('登录失败')
  }
}

function goRegister() {
  router.push('/register')
}
</script>

<style scoped>
label {
  display: block;
  margin-top: 12px;
}
input {
  width: 100%;
  padding: 6px 8px;
  margin-top: 4px;
  box-sizing: border-box;
}
button {
  margin-top: 16px;
  padding: 6px 12px;
}
</style>


