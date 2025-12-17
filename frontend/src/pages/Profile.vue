<template>
  <div class="card">
    <h2>个人中心</h2>
    <p>当前登录用户 ID：{{ userId || '未登录' }}</p>

    <div v-if="!userId" style="margin-top: 12px;">
      请先在右上角登录。
    </div>

    <div v-else class="sections">
      <!-- 修改密码 -->
      <section>
        <h3>修改密码</h3>
        <label>
          原密码
          <input v-model="pwdForm.oldPassword" type="password" />
        </label>
        <label>
          新密码
          <input v-model="pwdForm.newPassword" type="password" />
        </label>
        <button @click="changePassword">修改密码</button>
        <p v-if="pwdMessage">{{ pwdMessage }}</p>
      </section>

      <!-- 地址管理：新增 / 修改地址 -->
      <section>
        <h3>收货地址编辑</h3>
        <label>
          收货人姓名
          <input v-model="addrForm.receiverName" />
        </label>
        <label>
          收货电话
          <input v-model="addrForm.receiverPhone" />
        </label>
        <label>
          收货地址
          <input v-model="addrForm.fullAddress" />
        </label>
        <button @click="saveAddress">
          {{ editingId ? '保存修改' : '添加地址' }}
        </button>
        <p v-if="addrMessage">{{ addrMessage }}</p>
      </section>

      <!-- 地址列表展示 -->
      <section>
        <h3>我的地址</h3>
        <ul>
          <li v-for="a in addresses" :key="a.id">
            {{ a.receiverName }} - {{ a.receiverPhone }} - {{ a.fullAddress }}
            <button style="margin-left: 8px;" @click="editAddress(a)">编辑</button>
          </li>
        </ul>
      </section>
    </div>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { getUserId, addressApi, userApi } from '../api'

const userId = getUserId()

const pwdForm = reactive({
  oldPassword: '',
  newPassword: ''
})
const pwdMessage = ref('')

const addrForm = reactive({
  receiverName: '',
  receiverPhone: '',
  fullAddress: ''
})
const addrMessage = ref('')

const addresses = ref([])
const editingId = ref(null)
let pwdTimer = null
let addrTimer = null

function showPwdMessage(text) {
  pwdMessage.value = text
  if (pwdTimer) clearTimeout(pwdTimer)
  pwdTimer = setTimeout(() => {
    pwdMessage.value = ''
  }, 3000)
}

function showAddrMessage(text) {
  addrMessage.value = text
  if (addrTimer) clearTimeout(addrTimer)
  addrTimer = setTimeout(() => {
    addrMessage.value = ''
  }, 3000)
}

async function loadAddresses() {
  if (!userId) return
  const { data } = await addressApi.list(userId)
  addresses.value = data
}

async function changePassword() {
  if (!pwdForm.oldPassword || !pwdForm.newPassword) {
    showPwdMessage('请填写原密码和新密码')
    return
  }
  try {
    await userApi.changePassword(userId, {
      oldPassword: pwdForm.oldPassword,
      newPassword: pwdForm.newPassword
    })
    showPwdMessage('修改成功，请记住新密码')
    pwdForm.oldPassword = ''
    pwdForm.newPassword = ''
  } catch (e) {
    showPwdMessage('修改失败，原密码可能不正确')
  }
}

async function saveAddress() {
  if (!addrForm.receiverName || !addrForm.receiverPhone || !addrForm.fullAddress) {
    showAddrMessage('请完整填写收货信息')
    return
  }
  try {
    const payload = {
      receiverName: addrForm.receiverName,
      receiverPhone: addrForm.receiverPhone,
      fullAddress: addrForm.fullAddress,
      defaultAddress: true
    }
    if (editingId.value) {
      await addressApi.update(editingId.value, payload)
      showAddrMessage('修改成功')
    } else {
      await addressApi.add(userId, payload)
      showAddrMessage('添加成功')
    }
    addrForm.receiverName = ''
    addrForm.receiverPhone = ''
    addrForm.fullAddress = ''
    editingId.value = null
    await loadAddresses()
  } catch (e) {
    showAddrMessage('保存失败')
  }
}

function editAddress(a) {
  editingId.value = a.id
  addrForm.receiverName = a.receiverName
  addrForm.receiverPhone = a.receiverPhone
  addrForm.fullAddress = a.fullAddress
  showAddrMessage('正在编辑选中的地址，修改后点击“保存修改”')
}

onMounted(() => {
  loadAddresses()
})
</script>

<style scoped>
.sections {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
  gap: 24px;
  margin-top: 16px;
}
section h3 {
  margin-top: 0;
}
label {
  display: block;
  margin-bottom: 8px;
}
input {
  width: 100%;
  padding: 6px 8px;
  margin-top: 4px;
  box-sizing: border-box;
}
button {
  margin-top: 8px;
  padding: 6px 12px;
}
p {
  margin-top: 8px;
  font-size: 13px;
  color: #666;
}
</style>
