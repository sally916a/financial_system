<template>
  <div class="likelist-page">
    <h2>喜好清單</h2>

    <el-button class="add-btn" type="primary" @click="openAddDialog"> 新增喜好產品 </el-button>

    <el-table :data="likeList" border>
      <el-table-column prop="productName" label="產品名稱" />
      <el-table-column prop="price" label="產品價格" />
      <el-table-column prop="feeRate" label="手續費率" />
      <el-table-column prop="purchaseQuantity" label="購買數量" />
      <el-table-column prop="account" label="扣款帳號" />
      <el-table-column prop="totalAmount" label="總金額" />

      <el-table-column label="操作" width="180">
        <template #default="scope">
          <el-button type="primary" size="small" @click="editList(scope.row)"> 編輯 </el-button>

          <el-button type="danger" size="small" @click="deleteList(scope.row.sn)"> 刪除 </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '編輯喜好產品' : '新增喜好產品'"
      width="500"
    >
      <el-form :model="form">
        <el-form-item label="產品名稱">
          <el-select v-model="form.productNo" placeholder="請選擇產品" style="width: 100%">
            <el-option
              v-for="item in productOptions"
              :key="item.no"
              :label="item.productName"
              :value="item.no"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="購買數量">
          <el-input-number v-model="form.purchaseQuantity" :min="1" />
        </el-form-item>

        <el-form-item label="扣款帳號">
          <el-input v-model="form.account" />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false"> 取消 </el-button>

        <el-button type="primary" @click="save"> 儲存 </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { GET_PRODUCTS } from '@/api/product'
import {
  GET_LIKE_LISTS,
  CREATE_LIKE_LIST,
  UPDATE_LIKE_LIST,
  DELETE_LIKE_LIST,
} from '@/api/likeList'

const dialogVisible = ref(false)
const isEdit = ref(false)

const productOptions = ref([])
const likeList = ref([])

const form = ref({
  sn: null,
  productNo: null,
  purchaseQuantity: 1,
  account: '',
})

const fetchProducts = async () => {
  try {
    const response = await GET_PRODUCTS()
    productOptions.value = response.data
  } catch (error) {
    ElMessage.error('產品資料取得失敗')
  }
}

const fetchLikeList = async () => {
  try {
    const response = await GET_LIKE_LISTS()
    likeList.value = response.data
  } catch (error) {
    ElMessage.error('喜好產品資料取得失敗')
  }
}

const openAddDialog = async () => {
  await fetchProducts()
  isEdit.value = false

  form.value = {
    sn: null,
    productNo: null,
    purchaseQuantity: 1,
    account: '',
  }

  dialogVisible.value = true
}

const save = async () => {
  try {
    const payload = {
      userId: 'A1236456789',
      productNo: form.value.productNo,
      purchaseQuantity: form.value.purchaseQuantity,
      account: form.value.account,
    }

    if (isEdit.value) {
      await UPDATE_LIKE_LIST(form.value.sn, payload)
    } else {
      await CREATE_LIKE_LIST(payload)
    }

    await fetchLikeList()
    dialogVisible.value = false
  } catch (error) {
    ElMessage.error('儲存失敗')
  }
}

const editList = (row) => {
  isEdit.value = true

  form.value = {
    sn: row.sn,
    productNo: row.productNo,
    purchaseQuantity: row.purchaseQuantity,
    account: row.account,
  }

  dialogVisible.value = true
}

const deleteList = async (sn) => {
  try {
    await ElMessageBox.confirm('確定要刪除此喜好產品嗎？', '刪除確認', {
      confirmButtonText: '確定',
      cancelButtonText: '取消',
      type: 'warning',
    })

    await DELETE_LIKE_LIST(sn)

    await fetchLikeList()

    ElMessage.success('刪除成功')
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('刪除失敗')
    }
  }
}

onMounted(() => {
  fetchProducts()
  fetchLikeList()
})
</script>

<style scoped>
h2 {
  margin: 20px 0 10px;
}

.add-btn {
  margin-bottom: 10px;
}
</style>
