<template>
  <Layout>
    <div v-if="dish" class="detail-page">
      <div class="back-link" @click="goBack">
        <el-icon><ArrowLeft /></el-icon> 返回菜品广场
      </div>
      <el-row :gutter="32">
        <el-col :xs="24" :lg="12">
          <div class="image-card">
            <img :src="dish.imageUrl || 'https://placehold.co/600x400?text=' + dish.name" :alt="dish.name" />
            <div class="image-overlay">
              <el-tag :type="getCanteenType(dish.canteen)" size="large" effect="dark" round class="canteen-chip">
                <el-icon><Location /></el-icon> {{ dish.canteen }}
              </el-tag>
            </div>
          </div>
        </el-col>
        <el-col :xs="24" :lg="12">
          <div class="info-card">
            <div class="info-header">
              <h1>{{ dish.name }}</h1>
              <div class="price-tag">¥{{ dish.price }}</div>
            </div>
            <p class="info-desc">{{ dish.description }}</p>

            <div class="meta-row">
              <div class="meta-item">
                <el-icon :size="20" color="#ff6b6b"><TrendCharts /></el-icon>
                <div>
                  <span class="meta-value">{{ dish.hotScore }}</span>
                  <span class="meta-label">热度</span>
                </div>
              </div>
              <div class="meta-item">
                <el-icon :size="20" color="#4caf50"><CircleCheck /></el-icon>
                <div>
                  <span class="meta-value">{{ dish.likeCount }}</span>
                  <span class="meta-label">点赞</span>
                </div>
              </div>
              <div class="meta-item">
                <el-icon :size="20" color="#ef5350"><CircleClose /></el-icon>
                <div>
                  <span class="meta-value">{{ dish.dislikeCount }}</span>
                  <span class="meta-label">点踩</span>
                </div>
              </div>
            </div>

            <el-divider />

            <div class="vote-area">
              <h3>你的评价</h3>
              <div class="vote-actions">
                <button
                  class="vote-btn like-btn"
                  :class="{ active: dish.userVote === 'LIKE' }"
                  @click="handleVote('LIKE')"
                  :disabled="voting"
                >
                  <el-icon><CircleCheck /></el-icon>
                  <span>点赞</span>
                  <span class="count">{{ dish.likeCount }}</span>
                </button>
                <button
                  class="vote-btn dislike-btn"
                  :class="{ active: dish.userVote === 'DISLIKE' }"
                  @click="handleVote('DISLIKE')"
                  :disabled="voting"
                >
                  <el-icon><CircleClose /></el-icon>
                  <span>点踩</span>
                  <span class="count">{{ dish.dislikeCount }}</span>
                </button>
              </div>
            </div>

            <div class="canteen-info">
              <h4>所属食堂</h4>
              <div class="canteen-card" :class="getCanteenClass(dish.canteen)">
                <el-icon :size="28"><Dish /></el-icon>
                <div>
                  <span class="canteen-name">{{ dish.canteen }}</span>
                  <span class="canteen-desc">{{ getCanteenDesc(dish.canteen) }}</span>
                </div>
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </Layout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import Layout from '../../components/Layout.vue'
import { getDishDetail, toggleDishLike } from '../../api'
import { getCanteenType, getCanteenClass, getCanteenDesc } from '../../utils/helpers'
import { ElMessage } from 'element-plus'
import { ArrowLeft, Location } from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()
const dish = ref(null)
const voting = ref(false)

const goBack = () => router.push('/dishes')

const handleVote = async (type) => {
  if (voting.value) return
  voting.value = true
  try {
    const prevVote = dish.value.userVote
    await toggleDishLike(route.params.id, type)
    const res = await getDishDetail(route.params.id)
    dish.value = res.data
    const newVote = dish.value.userVote
    if (prevVote === type && !newVote) {
      ElMessage.success('已取消')
    } else if (newVote === type) {
      ElMessage.success(type === 'LIKE' ? '点赞成功' : '点踩成功')
    } else {
      ElMessage.success('已切换')
    }
  } catch (e) {
    ElMessage.error('操作失败')
  } finally {
    voting.value = false
  }
}

onMounted(async () => {
  const res = await getDishDetail(route.params.id)
  dish.value = res.data
})
</script>

<style scoped>
.detail-page {
  animation: fadeIn 0.4s ease;
}
@keyframes fadeIn {
  from { opacity: 0; transform: translateY(12px); }
  to { opacity: 1; transform: translateY(0); }
}
.back-link {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  color: #888;
  font-size: 14px;
  margin-bottom: 20px;
  cursor: pointer;
  transition: color 0.3s;
}
.back-link:hover {
  color: #ff6b6b;
}
.image-card {
  position: relative;
  border-radius: 24px;
  overflow: hidden;
  box-shadow: 0 12px 40px rgba(0,0,0,0.15);
  margin-bottom: 20px;
}
.image-card img {
  width: 100%;
  height: 420px;
  object-fit: cover;
  display: block;
}
.image-overlay {
  position: absolute;
  bottom: 20px;
  left: 20px;
}
.canteen-chip {
  font-size: 14px;
  font-weight: 600;
  padding: 6px 16px;
  display: flex;
  align-items: center;
  gap: 6px;
}
.info-card {
  background: white;
  border-radius: 24px;
  padding: 32px;
  box-shadow: 0 8px 32px rgba(0,0,0,0.06);
}
.info-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 16px;
}
.info-header h1 {
  font-size: 30px;
  font-weight: 800;
  color: #1a1a2e;
  margin: 0;
}
.price-tag {
  font-size: 28px;
  font-weight: 800;
  color: #ff6b6b;
  background: linear-gradient(135deg, #fff5f5 0%, #fff 100%);
  padding: 8px 20px;
  border-radius: 16px;
  white-space: nowrap;
}
.info-desc {
  font-size: 15px;
  color: #666;
  line-height: 1.8;
  margin-bottom: 24px;
}
.meta-row {
  display: flex;
  gap: 16px;
  margin-bottom: 24px;
}
.meta-item {
  flex: 1;
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 14px;
  border-radius: 16px;
  background: #f8f9fa;
}
.meta-value {
  display: block;
  font-size: 20px;
  font-weight: 700;
  color: #1a1a2e;
}
.meta-label {
  font-size: 12px;
  color: #999;
}
.vote-area h3 {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 12px;
}
.vote-actions {
  display: flex;
  gap: 16px;
  margin-bottom: 28px;
}
.vote-btn {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 14px;
  border-radius: 16px;
  border: 2px solid #e0e0e0;
  background: white;
  cursor: pointer;
  font-size: 15px;
  font-weight: 600;
  transition: all 0.3s;
  color: #666;
}
.vote-btn:hover {
  transform: translateY(-2px);
}
.vote-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
  transform: none;
}
.like-btn.active {
  border-color: #4caf50;
  background: #e8f5e9;
  color: #2e7d32;
}
.like-btn:not(.active):hover {
  border-color: #4caf50;
  background: #f1f8e9;
  color: #2e7d32;
}
.dislike-btn.active {
  border-color: #ef5350;
  background: #ffebee;
  color: #c62828;
}
.dislike-btn:not(.active):hover {
  border-color: #ef5350;
  background: #fce4ec;
  color: #c62828;
}
.vote-btn .count {
  margin-left: 4px;
  font-weight: 700;
}
.canteen-info h4 {
  font-size: 14px;
  color: #999;
  margin-bottom: 10px;
  font-weight: 500;
}
.canteen-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 18px 20px;
  border-radius: 16px;
  border: 2px solid transparent;
}
.canteen-name {
  display: block;
  font-size: 16px;
  font-weight: 700;
  color: #333;
}
.canteen-desc {
  font-size: 13px;
  color: #888;
}
.canteen-qimei { background: linear-gradient(135deg, #ffebee 0%, #fff 100%); border-color: #ffcdd2; }
.canteen-lingya { background: linear-gradient(135deg, #e3f2fd 0%, #fff 100%); border-color: #bbdefb; }
.canteen-pinzhang { background: linear-gradient(135deg, #e8f5e9 0%, #fff 100%); border-color: #c8e6c9; }

@media (max-width: 768px) {
  .info-header {
    flex-direction: column;
    gap: 12px;
  }
  .image-card img {
    height: 250px;
  }
  .info-card {
    padding: 20px;
  }
  .meta-row {
    flex-wrap: wrap;
  }
  .vote-actions {
    flex-direction: column;
  }
}
</style>
