<template>
  <div class="layout">
    <header class="header">
      <h1>简易秒杀系统</h1>
      <nav>
        <router-link to="/products">商品</router-link>
        <router-link to="/cart">购物车</router-link>
        <router-link to="/orders">订单</router-link>
        <router-link v-if="isLoggedIn" to="/profile">个人中心</router-link>
        <button v-if="isLoggedIn" class="link-button" @click="logout">退出登录</button>
        <router-link v-else to="/login">登录</router-link>
      </nav>
    </header>
    <main class="main">
      <router-view />
    </main>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { currentUserId, logoutUser } from './store/auth'

const router = useRouter()
const isLoggedIn = computed(() => !!currentUserId.value)

function logout() {
  logoutUser()
  router.push('/products')
}
</script>

<style>
body {
  margin: 0;
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif;
}
.layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 24px;
  background: #24292e;
  color: #fff;
}
.header nav a,
.header nav .link-button {
  color: #fff;
  margin-left: 12px;
  text-decoration: none;
}
.header nav .link-button {
  background: transparent;
  border: none;
  cursor: pointer;
  padding: 0;
}
.header nav a.router-link-active {
  font-weight: bold;
  text-decoration: underline;
}
.main {
  padding: 24px;
  background: #f5f5f5;
  flex: 1;
}
.card {
  background: #fff;
  border-radius: 8px;
  padding: 16px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}
</style>


