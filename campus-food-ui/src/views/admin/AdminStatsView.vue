<template>
  <Layout>
    <div class="page-hero">
      <h1>数据统计中心</h1>
      <p>实时掌握校园饮食动态与食堂运营数据</p>
    </div>

    <div class="stats-grid">
      <div class="stat-card orange">
        <div class="stat-icon"><el-icon :size="28"><Dish /></el-icon></div>
        <div class="stat-data">
          <span class="stat-num">{{ stats.dishCount || 0 }}</span>
          <span class="stat-label">菜品总数</span>
        </div>
      </div>
      <div class="stat-card blue">
        <div class="stat-icon"><el-icon :size="28"><Star /></el-icon></div>
        <div class="stat-data">
          <span class="stat-num">{{ stats.wishCount || 0 }}</span>
          <span class="stat-label">心愿总数</span>
        </div>
      </div>
      <div class="stat-card green">
        <div class="stat-icon"><el-icon :size="28"><CircleCheck /></el-icon></div>
        <div class="stat-data">
          <span class="stat-num">{{ stats.totalLikes || 0 }}</span>
          <span class="stat-label">总点赞</span>
        </div>
      </div>
      <div class="stat-card purple">
        <div class="stat-icon"><el-icon :size="28"><CircleClose /></el-icon></div>
        <div class="stat-data">
          <span class="stat-num">{{ stats.totalDislikes || 0 }}</span>
          <span class="stat-label">总点踩</span>
        </div>
      </div>
      <div class="stat-card red">
        <div class="stat-icon"><el-icon :size="28"><Dish /></el-icon></div>
        <div class="stat-data">
          <span class="stat-num">{{ canteenStats.qimei || 0 }}</span>
          <span class="stat-label">器美食堂</span>
        </div>
      </div>
      <div class="stat-card cyan">
        <div class="stat-icon"><el-icon :size="28"><Dish /></el-icon></div>
        <div class="stat-data">
          <span class="stat-num">{{ canteenStats.lingya || 0 }}</span>
          <span class="stat-label">令雅食堂</span>
        </div>
      </div>
      <div class="stat-card teal">
        <div class="stat-icon"><el-icon :size="28"><Dish /></el-icon></div>
        <div class="stat-data">
          <span class="stat-num">{{ canteenStats.pinzhang || 0 }}</span>
          <span class="stat-label">品正食堂</span>
        </div>
      </div>
      <div class="stat-card pink">
        <div class="stat-icon"><el-icon :size="28"><TrendCharts /></el-icon></div>
        <div class="stat-data">
          <span class="stat-num">{{ totalHotScore }}</span>
          <span class="stat-label">总热度</span>
        </div>
      </div>
    </div>

    <el-row :gutter="24" style="margin-top: 24px">
      <el-col :xs="24" :lg="8">
        <div class="chart-panel">
          <div class="chart-title">食堂菜品分布</div>
          <v-chart class="pie-chart" :option="pieOption" autoresize />
        </div>
      </el-col>
      <el-col :xs="24" :lg="8">
        <div class="chart-panel">
          <div class="chart-title">菜品热度 TOP10</div>
          <v-chart class="bar-chart" :option="dishBarOption" autoresize />
        </div>
      </el-col>
      <el-col :xs="24" :lg="8">
        <div class="chart-panel">
          <div class="chart-title">心愿热度 TOP10</div>
          <v-chart class="bar-chart" :option="wishBarOption" autoresize />
        </div>
      </el-col>
    </el-row>

    <el-row :gutter="24" style="margin-top: 24px">
      <el-col :xs="24">
        <div class="chart-panel">
          <div class="chart-title">各食堂热度对比</div>
          <v-chart class="canteen-chart" :option="canteenBarOption" autoresize />
        </div>
      </el-col>
    </el-row>
  </Layout>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import Layout from '../../components/Layout.vue'
import { getDishList, getWishList } from '../../api'

const dishes = ref([])
const wishes = ref([])
const stats = ref({})
const canteenStats = ref({ qimei: 0, lingya: 0, pinzhang: 0 })

const totalHotScore = computed(() => dishes.value.reduce((s, d) => s + d.hotScore, 0))

const pieOption = computed(() => ({
  tooltip: { trigger: 'item' },
  legend: { bottom: '5%', left: 'center' },
  series: [{
    type: 'pie',
    radius: ['40%', '70%'],
    avoidLabelOverlap: false,
    itemStyle: { borderRadius: 10, borderColor: '#fff', borderWidth: 2 },
    label: { show: false },
    emphasis: { label: { show: true, fontSize: 16, fontWeight: 'bold' } },
    data: [
      { value: canteenStats.value.qimei, name: '器美食堂', itemStyle: { color: '#ef5350' } },
      { value: canteenStats.value.lingya, name: '令雅食堂', itemStyle: { color: '#42a5f5' } },
      { value: canteenStats.value.pinzhang, name: '品正食堂', itemStyle: { color: '#66bb6a' } }
    ]
  }]
}))

const dishBarOption = computed(() => {
  const top = [...dishes.value].sort((a,b) => b.hotScore - a.hotScore).slice(0, 10)
  return {
    tooltip: { trigger: 'axis' },
    grid: { left: '3%', right: '4%', bottom: '3%', top: '3%', containLabel: true },
    xAxis: { type: 'value' },
    yAxis: { type: 'category', data: top.map(d => d.name), axisLabel: { width: 80, overflow: 'truncate' } },
    series: [{
      type: 'bar',
      data: top.map(d => d.hotScore),
      itemStyle: { borderRadius: [0, 8, 8, 0], color: '#ff6b6b' },
      barWidth: 16
    }]
  }
})

const wishBarOption = computed(() => {
  const top = [...wishes.value].sort((a,b) => b.likeCount - a.likeCount).slice(0, 10)
  return {
    tooltip: { trigger: 'axis' },
    grid: { left: '3%', right: '4%', bottom: '3%', top: '3%', containLabel: true },
    xAxis: { type: 'value' },
    yAxis: { type: 'category', data: top.map(w => w.title), axisLabel: { width: 80, overflow: 'truncate' } },
    series: [{
      type: 'bar',
      data: top.map(w => w.likeCount),
      itemStyle: { borderRadius: [0, 8, 8, 0], color: '#ffa726' },
      barWidth: 16
    }]
  }
})

const canteenBarOption = computed(() => {
  const qimeiHot = dishes.value.filter(d => d.canteen === '器美食堂').reduce((s,d) => s + d.hotScore, 0)
  const lingyaHot = dishes.value.filter(d => d.canteen === '令雅食堂').reduce((s,d) => s + d.hotScore, 0)
  const pinzhangHot = dishes.value.filter(d => d.canteen === '品正食堂').reduce((s,d) => s + d.hotScore, 0)
  const qimeiLike = dishes.value.filter(d => d.canteen === '器美食堂').reduce((s,d) => s + d.likeCount, 0)
  const lingyaLike = dishes.value.filter(d => d.canteen === '令雅食堂').reduce((s,d) => s + d.likeCount, 0)
  const pinzhangLike = dishes.value.filter(d => d.canteen === '品正食堂').reduce((s,d) => s + d.likeCount, 0)

  return {
    tooltip: { trigger: 'axis' },
    legend: { data: ['热度', '点赞'], bottom: 0 },
    grid: { left: '3%', right: '4%', bottom: '15%', top: '5%', containLabel: true },
    xAxis: { type: 'category', data: ['器美食堂', '令雅食堂', '品正食堂'] },
    yAxis: { type: 'value' },
    series: [
      { name: '热度', type: 'bar', data: [qimeiHot, lingyaHot, pinzhangHot], itemStyle: { color: '#ff6b6b', borderRadius: [8, 8, 0, 0] }, barWidth: 30 },
      { name: '点赞', type: 'bar', data: [qimeiLike, lingyaLike, pinzhangLike], itemStyle: { color: '#42a5f5', borderRadius: [8, 8, 0, 0] }, barWidth: 30 }
    ]
  }
})

onMounted(async () => {
  const [dishRes, wishRes] = await Promise.all([
    getDishList(),
    getWishList()
  ])
  dishes.value = dishRes.data
  wishes.value = wishRes.data

  canteenStats.value = {
    qimei: dishes.value.filter(d => d.canteen === '器美食堂').length,
    lingya: dishes.value.filter(d => d.canteen === '令雅食堂').length,
    pinzhang: dishes.value.filter(d => d.canteen === '品正食堂').length
  }

  stats.value = {
    dishCount: dishes.value.length,
    wishCount: wishes.value.length,
    totalLikes: dishes.value.reduce((s, d) => s + d.likeCount, 0),
    totalDislikes: dishes.value.reduce((s, d) => s + d.dislikeCount, 0)
  }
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
.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 20px;
  margin-bottom: 24px;
}
.stat-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 20px;
  border-radius: 20px;
  background: white;
  box-shadow: 0 4px 16px rgba(0,0,0,0.06);
  transition: all 0.3s;
}
.stat-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 12px 32px rgba(0,0,0,0.1);
}
.stat-icon {
  width: 52px;
  height: 52px;
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
}
.orange .stat-icon { background: linear-gradient(135deg, #ff6b6b 0%, #feca57 100%); }
.blue .stat-icon { background: linear-gradient(135deg, #42a5f5 0%, #1e88e5 100%); }
.green .stat-icon { background: linear-gradient(135deg, #66bb6a 0%, #43a047 100%); }
.purple .stat-icon { background: linear-gradient(135deg, #ab47bc 0%, #8e24aa 100%); }
.red .stat-icon { background: linear-gradient(135deg, #ef5350 0%, #e53935 100%); }
.cyan .stat-icon { background: linear-gradient(135deg, #26c6da 0%, #00acc1 100%); }
.teal .stat-icon { background: linear-gradient(135deg, #26a69a 0%, #00897b 100%); }
.pink .stat-icon { background: linear-gradient(135deg, #ec407a 0%, #d81b60 100%); }
.stat-data {
  display: flex;
  flex-direction: column;
}
.stat-num {
  font-size: 26px;
  font-weight: 800;
  color: #1a1a2e;
}
.stat-label {
  font-size: 13px;
  color: #999;
}
.chart-panel {
  background: white;
  border-radius: 24px;
  padding: 24px;
  box-shadow: 0 8px 32px rgba(0,0,0,0.06);
  margin-bottom: 24px;
}
.chart-title {
  font-size: 16px;
  font-weight: 700;
  color: #1a1a2e;
  margin-bottom: 16px;
}
.pie-chart { height: 300px; }
.bar-chart { height: 320px; }
.canteen-chart { height: 360px; }

@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: repeat(auto-fill, minmax(140px, 1fr));
    gap: 12px;
  }
}
</style>
