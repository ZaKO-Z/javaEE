<template>
  <div class="card">
    <h2>购物车</h2>
    <p v-if="!userId">请先登录。</p>
    <table v-if="items.length">
      <thead>
        <tr>
          <th>商品</th>
          <th>单价</th>
          <th>数量</th>
          <th>小计</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in items" :key="item.id">
          <td>{{ item.product.name }}</td>
          <td>¥{{ item.product.miaoshaPrice }}</td>
          <td>
            <button @click="decrease(item.product.id)">-</button>
            {{ item.quantity }}
            <button @click="increase(item.product.id)">+</button>
          </td>
          <td>¥{{ item.product.miaoshaPrice * item.quantity }}</td>
        </tr>
      </tbody>
    </table>
    <p v-else>购物车为空</p>

    <div v-if="items.length">
      <h3>收货地址</h3>
      <div v-if="addresses.length">
        <select v-model="selectedAddressId">
          <option v-for="a in addresses" :key="a.id" :value="a.id">
            {{ a.receiverName }} - {{ a.fullAddress }}
          </option>
        </select>
      </div>
      <p v-else>当前无收货地址，请先到个人中心添加收货地址。</p>
      <div style="margin-top: 12px;">
        <button @click="checkout">去结算</button>
      </div>
    </div>
    <p v-if="message">{{ message }}</p>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { getUserId, cartApi, addressApi, orderApi } from '../api'

const userId = getUserId()
const items = ref([])
const addresses = ref([])
const selectedAddressId = ref(null)
const message = ref('')
let timer = null

function showMessage(text) {
  message.value = text
  if (timer) clearTimeout(timer)
  timer = setTimeout(() => {
    message.value = ''
  }, 3000)
}

async function loadCart() {
  if (!userId) return
  const { data } = await cartApi.list(userId)
  items.value = data
}

async function loadAddresses() {
  if (!userId) return
  const { data } = await addressApi.list(userId)
  addresses.value = data
  if (data.length) {
    selectedAddressId.value = data[0].id
  }
}

async function increase(pid) {
  const { data } = await cartApi.increase(userId, pid)
  showMessage(data)
  await loadCart()
}
async function decrease(pid) {
  const { data } = await cartApi.decrease(userId, pid)
  showMessage(data)
  await loadCart()
}

async function checkout() {
  if (!selectedAddressId.value) {
    showMessage('请选择收货地址')
    return
  }
  const { data } = await orderApi.create(userId, selectedAddressId.value)
  showMessage('下单成功，订单号：' + data.id)
  await loadCart()
}

onMounted(() => {
  loadCart()
  loadAddresses()
})
</script>

<style scoped>
table {
  width: 100%;
  border-collapse: collapse;
  margin-top: 12px;
}
th,
td {
  border: 1px solid #eee;
  padding: 8px;
}
button {
  padding: 2px 8px;
}
select {
  padding: 4px 8px;
}
</style>


