<template>
  <div class="page">
    <div class="header">
      <h1>金融商品喜好紀錄系統</h1>
    </div>

    <ProductView />

    <LikeListView />
  </div>
</template>

<script setup>
import ProductView from '@/views/product/ProductView.vue'
import LikeListView from '@/views/likeList/LikeListView.vue'
</script>

<style scoped>
.page {
  padding: 30px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}
</style>
