<template>
  <div class="card">
    <h2>我的订单</h2>
    <p v-if="!userId">请先登录。</p>
    <ul v-else>
      <li v-for="o in orders" :key="o.id">
        订单号：{{ o.id }} 金额：¥{{ o.totalAmount }} 状态：{{ o.status }}
      </li>
    </ul>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { getUserId, orderApi } from '../api'

const userId = getUserId()
const orders = ref([])

async function load() {
  if (!userId) return
  const { data } = await orderApi.list(userId)
  orders.value = data
}

onMounted(load)
</script>


