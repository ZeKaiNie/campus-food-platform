<template>
  <Layout>
    <div class="page-hero">
      <h1>热度排行</h1>
      <p>看看哪些菜品和心愿最受同学们欢迎</p>
    </div>
    <el-row :gutter="24">
      <el-col :xs="24" :lg="12">
        <div class="rank-card">
          <div class="rank-header">
            <div class="rank-title">
              <el-icon :size="22" color="#ff6b6b"><Food /></el-icon>
              <span>菜品热度 TOP10</span>
            </div>
          </div>
          <div class="rank-list">
            <div
              v-for="(dish, index) in dishRanking"
              :key="dish.id"
              class="rank-item"
              :class="{ top3: index < 3 }"
            >
              <div class="rank-medal" :class="{ gold: index === 0, silver: index === 1, bronze: index === 2 }">
                <span v-if="index < 3"><el-icon><Trophy /></el-icon></span>
                <span v-else>{{ index + 1 }}</span>
              </div>
              <img :src="dish.imageUrl || 'https://placehold.co/60x60?text=' + dish.name" class="rank-img" />
              <div class="rank-info">
                <span class="rank-name">{{ dish.name }}</span>
                <div class="rank-meta">
                  <el-tag :type="getCanteenType(dish.canteen)" size="small" effect="light" round>{{ dish.canteen }}</el-tag>
                  <span class="rank-price">¥{{ dish.price }}</span>
                </div>
              </div>
              <div class="rank-score">
                <el-icon><TrendCharts /></el-icon>
                <span>{{ dish.likeCount }}</span>
              </div>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :xs="24" :lg="12">
        <div class="rank-card">
          <div class="rank-header">
            <div class="rank-title">
              <el-icon :size="22" color="#ffa726"><Star /></el-icon>
              <span>心愿热度 TOP10</span>
            </div>
          </div>
          <div class="rank-list">
            <div
              v-for="(wish, index) in wishRanking"
              :key="wish.id"
              class="rank-item"
              :class="{ top3: index < 3 }"
            >
              <div class="rank-medal" :class="{ gold: index === 0, silver: index === 1, bronze: index === 2 }">
                <span v-if="index < 3"><el-icon><Trophy /></el-icon></span>
                <span v-else>{{ index + 1 }}</span>
              </div>
              <div class="rank-info" style="flex:1">
                <span class="rank-name">{{ wish.title }}</span>
                <span class="rank-desc">{{ wish.description }}</span>
              </div>
              <div class="rank-score">
                <el-icon><Star /></el-icon>
                <span>{{ wish.likeCount }}</span>
              </div>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>
  </Layout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import Layout from '../../components/Layout.vue'
import { getDishRanking, getWishRanking } from '../../api'
import { getCanteenType } from '../../utils/helpers'

const dishRanking = ref([])
const wishRanking = ref([])

onMounted(async () => {
  const [dishRes, wishRes] = await Promise.all([
    getDishRanking(),
    getWishRanking()
  ])
  dishRanking.value = dishRes.data
  wishRanking.value = wishRes.data
})
</script>

<style scoped>
.page-hero {
  margin-bottom: 28px;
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
.rank-card {
  background: white;
  border-radius: 24px;
  padding: 24px;
  box-shadow: 0 8px 32px rgba(0,0,0,0.06);
  margin-bottom: 20px;
}
.rank-header {
  margin-bottom: 20px;
  padding-bottom: 16px;
  border-bottom: 1px solid #f0f0f0;
}
.rank-title {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 18px;
  font-weight: 700;
  color: #1a1a2e;
}
.rank-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.rank-item {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 14px;
  border-radius: 16px;
  background: #f8f9fa;
  transition: all 0.3s;
}
.rank-item:hover {
  background: #eef1f5;
  transform: translateX(4px);
}
.rank-item.top3 {
  background: linear-gradient(90deg, #fff9f0 0%, #fff 100%);
  border: 1px solid #fff3e0;
}
.rank-medal {
  width: 36px;
  height: 36px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #e0e0e0;
  color: #666;
  border-radius: 50%;
  font-weight: bold;
  font-size: 14px;
  flex-shrink: 0;
}
.rank-medal.gold { background: linear-gradient(135deg, #ffd700 0%, #ffb300 100%); color: white; box-shadow: 0 4px 12px rgba(255,183,0,0.4); }
.rank-medal.silver { background: linear-gradient(135deg, #c0c0c0 0%, #a0a0a0 100%); color: white; }
.rank-medal.bronze { background: linear-gradient(135deg, #cd7f32 0%, #b87333 100%); color: white; }
.rank-img {
  width: 52px;
  height: 52px;
  border-radius: 12px;
  object-fit: cover;
  flex-shrink: 0;
}
.rank-info {
  display: flex;
  flex-direction: column;
  flex: 1;
  gap: 6px;
}
.rank-name {
  font-weight: 700;
  color: #1a1a2e;
  font-size: 15px;
}
.rank-meta {
  display: flex;
  align-items: center;
  gap: 10px;
}
.rank-price {
  color: #ff6b6b;
  font-size: 14px;
  font-weight: 600;
}
.rank-desc {
  color: #999;
  font-size: 13px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
.rank-score {
  display: flex;
  align-items: center;
  gap: 4px;
  color: #ff6b6b;
  font-weight: 800;
  font-size: 16px;
  flex-shrink: 0;
}

@media (max-width: 768px) {
  .rank-item {
    gap: 10px;
    padding: 10px;
  }
}
</style>
