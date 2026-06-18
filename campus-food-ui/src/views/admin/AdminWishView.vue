<template>
  <Layout>
    <div class="page-hero">
      <h1>心愿管理</h1>
      <p>管理同学们的心愿菜品，了解大家想吃什么</p>
    </div>
    <div class="table-card">
      <el-table :data="wishes" v-loading="loading" stripe style="border-radius: 16px; overflow: hidden">
        <el-table-column type="index" width="50" />
        <el-table-column prop="title" label="心愿菜品" min-width="160" />
        <el-table-column prop="description" label="描述" min-width="250" show-overflow-tooltip />
        <el-table-column prop="likeCount" label="点赞数" width="110">
          <template #default="{ row }">
            <el-tag type="warning" size="small" effect="dark" round>
              <el-icon><Star /></el-icon> {{ row.likeCount }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="发布时间" width="160">
          <template #default="{ row }">
            <span style="color: #999; font-size: 13px">{{ formatDate(row.createTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="110" fixed="right">
          <template #default="{ row }">
            <el-button type="danger" :icon="Delete" circle size="small" @click="handleDelete(row)" />
          </template>
        </el-table-column>
      </el-table>
    </div>
  </Layout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import Layout from '../../components/Layout.vue'
import { getWishList, deleteWish } from '../../api'
import { formatDate } from '../../utils/helpers'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Delete, Star } from '@element-plus/icons-vue'

const wishes = ref([])
const loading = ref(false)

const fetchData = async () => {
  loading.value = true
  const res = await getWishList()
  wishes.value = res.data
  loading.value = false
}

const handleDelete = (row) => {
  ElMessageBox.confirm(`确定删除心愿 "${row.title}" 吗？`, '提示', {
    type: 'warning'
  }).then(async () => {
    await deleteWish(row.id)
    ElMessage.success('删除成功')
    fetchData()
  })
}

onMounted(fetchData)
</script>

<style scoped>
.page-hero {
  margin-bottom: 20px;
}
.page-hero h1 {
  font-size: 28px;
  font-weight: 700;
  color: #1a1a2e;
  margin-bottom: 6px;
}
.page-hero p {
  color: #888;
  font-size: 15px;
}
.table-card {
  background: white;
  border-radius: 20px;
  padding: 4px;
  box-shadow: 0 8px 32px rgba(0,0,0,0.06);
  overflow-x: auto;
}
</style>
