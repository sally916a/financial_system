<template>
  <div class="product-page">
    <h2>產品清單</h2>

    <el-button class="add-btn" type="primary" @click="openAddProductDialog"> 新增產品 </el-button>

    <el-table :data="filteredProducts" border style="margin-bottom: 30px">
      <el-table-column prop="productName" label="產品名稱" />
      <el-table-column prop="price" label="產品價格" />
      <el-table-column prop="feeRate" label="手續費率" />

      <el-table-column label="操作" width="180">
        <template #default="scope">
          <el-button type="primary" size="small" @click="editProduct(scope.row)"> 編輯 </el-button>
          <el-button type="danger" size="small" @click="deleteProduct(scope.row.no)">
            刪除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog
      v-model="productDialogVisible"
      :title="isProductEdit ? '編輯產品' : '新增產品'"
      width="500"
    >
      <el-form :model="productForm">
        <el-form-item label="產品名稱">
          <el-input v-model="productForm.productName" />
        </el-form-item>

        <el-form-item label="產品價格">
          <el-input-number v-model="productForm.price" :min="0" />
        </el-form-item>

        <el-form-item label="手續費率">
          <el-input-number v-model="productForm.feeRate" :min="0" :step="0.01" />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="productDialogVisible = false"> 取消 </el-button>

        <el-button type="primary" @click="saveProduct"> 儲存 </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { GET_PRODUCTS, CREATE_PRODUCT, UPDATE_PRODUCT, DELETE_PRODUCT } from '@/api/product'

const keyword = ref('')
const productOptions = ref([])

const productDialogVisible = ref(false)
const isProductEdit = ref(false)

const productForm = ref({
  no: null,
  productName: '',
  price: 0,
  feeRate: 0,
})

const filteredProducts = computed(() => {
  if (!keyword.value) return productOptions.value

  const key = keyword.value.toLowerCase()

  return productOptions.value.filter((item) => {
    return Object.values(item).some((val) => String(val).toLowerCase().includes(key))
  })
})

const fetchProducts = async () => {
  try {
    const response = await GET_PRODUCTS()
    productOptions.value = response.data
  } catch (error) {
    console.error('Error fetching products:', error)
  }
}

const openAddProductDialog = () => {
  isProductEdit.value = false

  productForm.value = {
    no: null,
    productName: '',
    price: 0,
    feeRate: 0,
  }

  productDialogVisible.value = true
}

const editProduct = (row) => {
  isProductEdit.value = true
  productForm.value = { ...row }
  productDialogVisible.value = true
}

const saveProduct = async () => {
  try {
    const payload = {
      productName: productForm.value.productName,
      price: productForm.value.price,
      feeRate: productForm.value.feeRate,
    }

    if (isProductEdit.value) {
      await UPDATE_PRODUCT(productForm.value.no, payload)
    } else {
      await CREATE_PRODUCT(payload)
    }

    await fetchProducts()
    window.location.reload()
    productDialogVisible.value = false
  } catch (error) {
    ElMessage.error('產品儲存失敗')
  }
}

const deleteProduct = async (no) => {
  try {
    await ElMessageBox.confirm('確定要刪除此產品嗎？', '刪除確認', {
      confirmButtonText: '確定',
      cancelButtonText: '取消',
      type: 'warning',
    })

    await DELETE_PRODUCT(no)
    await fetchProducts()

    ElMessage.success('產品刪除成功')
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('產品刪除失敗，請確認該產品是否被喜好產品使用中')
    }
  }
}

onMounted(() => {
  fetchProducts()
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
