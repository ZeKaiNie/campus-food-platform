<template>
  <Layout>
    <div class="page-hero">
      <h1>菜品广场</h1>
      <p>探索四川轻化工大学三大食堂的美味佳肴</p>
    </div>

    <div class="canteen-tabs">
      <div
        v-for="tab in canteenTabs"
        :key="tab.value"
        class="canteen-tab"
        :class="{ active: activeCanteen === tab.value, [tab.class]: true }"
        @click="activeCanteen = tab.value"
      >
        <div class="tab-icon"><el-icon :size="20"><Dish /></el-icon></div>
        <div class="tab-text">
          <span class="tab-name">{{ tab.label }}</span>
          <span class="tab-count">{{ tab.count }} 道菜</span>
        </div>
      </div>
    </div>

    <div class="toolbar">
      <el-input
        v-model="searchKey"
        placeholder="搜索菜品..."
        :prefix-icon="Search"
        clearable
        class="search-input"
      />
      <el-radio-group v-model="sortBy" size="small">
        <el-radio-button label="time">最新</el-radio-button>
        <el-radio-button label="hot">热度</el-radio-button>
        <el-radio-button label="likes">点赞</el-radio-button>
      </el-radio-group>
    </div>

    <div class="dish-grid">
      <div
        v-for="dish in filteredDishes"
        :key="dish.id"
        class="dish-card"
        @click="goDetail(dish.id)"
      >
        <div class="card-image">
          <img :src="dish.imageUrl || 'https://placehold.co/400x260?text=' + dish.name" :alt="dish.name" />
          <div class="canteen-tag" :class="getCanteenClass(dish.canteen)">
            {{ dish.canteen }}
          </div>
          <div class="hot-badge" v-if="dish.hotScore > 50">
            <el-icon><TrendCharts /></el-icon> 热门
          </div>
          <div v-if="dish.userVote" class="voted-badge" :class="{ liked: dish.userVote === 'LIKE', disliked: dish.userVote === 'DISLIKE' }">
            {{ dish.userVote === 'LIKE' ? '已赞' : '已踩' }}
          </div>
        </div>
        <div class="card-body">
          <div class="card-header-row">
            <h3>{{ dish.name }}</h3>
            <span class="price">¥{{ dish.price }}</span>
          </div>
          <p class="desc">{{ dish.description }}</p>
          <div class="card-footer">
            <div class="stat-group">
              <span class="stat like"><el-icon><CircleCheck /></el-icon> {{ dish.likeCount }}</span>
              <span class="stat dislike"><el-icon><CircleClose /></el-icon> {{ dish.dislikeCount }}</span>
            </div>
            <span class="heat"><el-icon><TrendCharts /></el-icon> {{ dish.hotScore }}</span>
          </div>
        </div>
      </div>
    </div>
  </Layout>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import Layout from '../../components/Layout.vue'
import { getDishList } from '../../api'
import { getCanteenClass } from '../../utils/helpers'
import { Search } from '@element-plus/icons-vue'

const router = useRouter()
const dishes = ref([])
const searchKey = ref('')
const sortBy = ref('time')
const activeCanteen = ref('all')

const canteenTabs = computed(() => [
  { label: '全部食堂', value: 'all', class: '', count: dishes.value.length },
  { label: '器美食堂', value: '器美食堂', class: 'tab-qimei', count: dishes.value.filter(d => d.canteen === '器美食堂').length },
  { label: '令雅食堂', value: '令雅食堂', class: 'tab-lingya', count: dishes.value.filter(d => d.canteen === '令雅食堂').length },
  { label: '品正食堂', value: '品正食堂', class: 'tab-pinzhang', count: dishes.value.filter(d => d.canteen === '品正食堂').length }
])

const filteredDishes = computed(() => {
  let result = dishes.value.filter(d => d.name.includes(searchKey.value))
  if (activeCanteen.value !== 'all') {
    result = result.filter(d => d.canteen === activeCanteen.value)
  }
  if (sortBy.value === 'hot') {
    result = [...result].sort((a, b) => b.hotScore - a.hotScore)
  } else if (sortBy.value === 'likes') {
    result = [...result].sort((a, b) => b.likeCount - a.likeCount)
  } else {
    result = [...result].sort((a, b) => new Date(b.createTime) - new Date(a.createTime))
  }
  return result
})

const goDetail = (id) => {
  router.push(`/dishes/${id}`)
}

onMounted(async () => {
  const res = await getDishList()
  dishes.value = res.data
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
.canteen-tabs {
  display: flex;
  gap: 14px;
  margin-bottom: 24px;
  overflow-x: auto;
  padding-bottom: 4px;
}
.canteen-tab {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 14px 20px;
  border-radius: 16px;
  background: white;
  border: 2px solid transparent;
  cursor: pointer;
  transition: all 0.3s;
  min-width: 160px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.04);
}
.canteen-tab:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 20px rgba(0,0,0,0.08);
}
.canteen-tab.active {
  border-color: #ff6b6b;
  background: linear-gradient(135deg, #fff5f5 0%, #fff 100%);
  box-shadow: 0 8px 24px rgba(255,107,107,0.15);
}
.canteen-tab.active.tab-qimei { border-color: #e53935; background: linear-gradient(135deg, #ffebee 0%, #fff 100%); }
.canteen-tab.active.tab-lingya { border-color: #1e88e5; background: linear-gradient(135deg, #e3f2fd 0%, #fff 100%); }
.canteen-tab.active.tab-pinzhang { border-color: #43a047; background: linear-gradient(135deg, #e8f5e9 0%, #fff 100%); }
.tab-icon {
  width: 40px;
  height: 40px;
  border-radius: 12px;
  background: #f5f5f5;
  display: flex;
  align-items: center;
  justify-content: center;
}
.tab-text {
  display: flex;
  flex-direction: column;
}
.tab-name {
  font-size: 15px;
  font-weight: 600;
  color: #333;
}
.tab-count {
  font-size: 12px;
  color: #999;
}
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  gap: 16px;
  flex-wrap: wrap;
}
.search-input {
  width: 320px;
}
:deep(.search-input .el-input__wrapper) {
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.04);
}
.dish-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 24px;
}
.dish-card {
  background: white;
  border-radius: 20px;
  overflow: hidden;
  cursor: pointer;
  box-shadow: 0 4px 16px rgba(0,0,0,0.06);
  transition: all 0.35s cubic-bezier(0.4, 0, 0.2, 1);
  border: 1px solid rgba(0,0,0,0.04);
}
.dish-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 20px 40px rgba(0,0,0,0.12);
}
.card-image {
  position: relative;
  height: 200px;
  overflow: hidden;
}
.card-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s;
}
.dish-card:hover .card-image img {
  transform: scale(1.08);
}
.canteen-tag {
  position: absolute;
  top: 12px;
  left: 12px;
  padding: 4px 12px;
  border-radius: 20px;
  font-size: 12px;
  font-weight: 600;
  color: white;
}
.tag-qimei { background: linear-gradient(135deg, #e53935 0%, #ef5350 100%); }
.tag-lingya { background: linear-gradient(135deg, #1e88e5 0%, #42a5f5 100%); }
.tag-pinzhang { background: linear-gradient(135deg, #43a047 0%, #66bb6a 100%); }
.hot-badge {
  position: absolute;
  top: 12px;
  right: 12px;
  background: linear-gradient(135deg, #ff6b6b 0%, #feca57 100%);
  color: white;
  padding: 4px 12px;
  border-radius: 20px;
  font-size: 12px;
  font-weight: 600;
  display: flex;
  align-items: center;
  gap: 4px;
  box-shadow: 0 4px 12px rgba(255,107,107,0.3);
}
.voted-badge {
  position: absolute;
  bottom: 12px;
  right: 12px;
  padding: 4px 10px;
  border-radius: 20px;
  font-size: 11px;
  font-weight: 600;
}
.voted-badge.liked { background: #e8f5e9; color: #2e7d32; }
.voted-badge.disliked { background: #ffebee; color: #c62828; }
.card-body {
  padding: 18px 20px 20px;
}
.card-header-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}
.card-header-row h3 {
  font-size: 17px;
  font-weight: 700;
  color: #1a1a2e;
}
.price {
  font-size: 20px;
  font-weight: 800;
  color: #ff6b6b;
}
.desc {
  color: #888;
  font-size: 13px;
  line-height: 1.5;
  margin-bottom: 14px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}
.card-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 12px;
  border-top: 1px solid #f0f0f0;
}
.stat-group {
  display: flex;
  gap: 14px;
}
.stat {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 13px;
  font-weight: 500;
}
.like { color: #4caf50; }
.dislike { color: #ef5350; }
.heat {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 13px;
  font-weight: 700;
  color: #ff8f00;
}

@media (max-width: 768px) {
  .dish-grid {
    grid-template-columns: 1fr;
    gap: 16px;
  }
  .toolbar {
    flex-direction: column;
  }
  .search-input {
    width: 100%;
  }
  .canteen-tabs {
    gap: 8px;
  }
  .canteen-tab {
    min-width: 120px;
    padding: 10px 14px;
  }
}
</style>
