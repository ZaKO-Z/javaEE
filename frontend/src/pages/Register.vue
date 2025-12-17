<template>
  <div class="card" style="max-width: 400px; margin: 0 auto;">
    <h2>注册</h2>
    <div>
      <label>用户名</label>
      <input v-model="form.username" />
    </div>
    <div>
      <label>密码</label>
      <input v-model="form.password" type="password" />
    </div>
    <div>
      <label>手机号</label>
      <input v-model="form.phone" />
    </div>
    <button @click="register">注册并登录</button>
    <button style="margin-left: 8px;" @click="goLogin">已有账号？去登录</button>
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
  username: '',
  password: '',
  phone: ''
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

async function register() {
  try {
    const { data } = await authApi.register({
      username: form.username,
      password: form.password,
      phone: form.phone || '13800000000'
    })
    loginUser(data.id)
    showMessage('注册并登录成功')
    router.push('/products')
  } catch (e) {
    showMessage('注册失败')
  }
}

function goLogin() {
  router.push('/login')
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


