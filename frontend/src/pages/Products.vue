<template>
  <div class="card">
    <h2>商品列表（秒杀）</h2>
    <div class="grid">
      <div v-for="p in products" :key="p.id" class="product">
        <img :src="p.imageUrl" alt="" />
        <h3>{{ p.name }}</h3>
        <p>{{ p.description }}</p>
        <p>原价：¥{{ p.price }} 秒杀价：<strong>¥{{ p.miaoshaPrice }}</strong></p>
        <p>库存：{{ p.stock }}</p>
        <button :disabled="!userId" @click="miaosha(p.id)">立即秒杀</button>
      </div>
    </div>
    <p v-if="message">{{ message }}</p>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { getUserId, productApi } from '../api'

const router = useRouter()
const products = ref([])
const message = ref('')
let timer = null

function showMessage(text) {
  message.value = text
  if (timer) clearTimeout(timer)
  timer = setTimeout(() => {
    message.value = ''
  }, 3000)
}
const userId = getUserId()

async function load() {
  const { data } = await productApi.list()
  products.value = data
}

async function miaosha(id) {
  if (!userId) {
    router.push('/login')
    return
  }
  const { data } = await productApi.miaosha(id, userId)
  showMessage(data)
  await load()
}

onMounted(load)
</script>

<style scoped>
.grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(240px, 1fr));
  gap: 16px;
  margin-top: 16px;
}
.product img {
  width: 100%;
  height: 150px;
  object-fit: cover;
  border-radius: 6px;
}
.product button {
  margin-top: 8px;
  padding: 6px 12px;
}
</style>


