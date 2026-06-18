<template>
  <Layout>
    <div class="page-hero">
      <h1>心愿墙</h1>
      <p>说出你想吃的菜品，让食堂听见你的声音</p>
    </div>
    <div class="toolbar">
      <el-button type="primary" :icon="Plus" @click="showDialog = true" class="add-btn">发布心愿</el-button>
    </div>
    <div class="wish-grid">
      <div v-for="wish in wishes" :key="wish.id" class="wish-card">
        <div class="wish-icon">
          <el-icon :size="28" color="#ffa726"><Star /></el-icon>
        </div>
        <div class="wish-body">
          <div class="wish-meta">
            <el-tag size="small" effect="light" round type="warning">心愿</el-tag>
            <span class="wish-time">{{ formatDate(wish.createTime) }}</span>
          </div>
          <h3 class="wish-title">{{ wish.title }}</h3>
          <p class="wish-desc">{{ wish.description }}</p>
        </div>
        <div class="wish-action">
          <button class="like-btn" :class="{ active: wish.liked }" @click="handleLike(wish)">
            <el-icon><Star /></el-icon>
            <span>{{ wish.likeCount }}</span>
          </button>
        </div>
      </div>
    </div>

    <el-dialog v-model="showDialog" title="发布心愿菜品" width="520px" :close-on-click-modal="false">
      <el-form :model="form" :rules="wishRules" ref="formRef" label-width="90px">
        <el-form-item label="菜品名称" prop="title">
          <el-input v-model="form.title" placeholder="想吃什么菜品？" />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" type="textarea" :rows="4" placeholder="详细描述你想要的菜品..." />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showDialog = false">取消</el-button>
        <el-button type="primary" @click="submitWish">发布</el-button>
      </template>
    </el-dialog>
  </Layout>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import Layout from '../../components/Layout.vue'
import { getWishList, createWish, toggleWishLike } from '../../api'
import { formatDate } from '../../utils/helpers'
import { ElMessage } from 'element-plus'
import { Plus, Star } from '@element-plus/icons-vue'

const wishes = ref([])
const showDialog = ref(false)
const formRef = ref()
const form = reactive({ title: '', description: '' })

const wishRules = {
  title: [{ required: true, message: '请输入菜品名称', trigger: 'blur' }],
  description: [{ required: true, message: '请输入描述', trigger: 'blur' }]
}

const handleLike = async (wish) => {
  try {
    await toggleWishLike(wish.id)
    const wasLiked = wish.liked
    wish.liked = !wasLiked
    wish.likeCount += wasLiked ? -1 : 1
    ElMessage.success(wasLiked ? '已取消点赞' : '点赞成功')
  } catch (e) {
    // ignore
  }
}

const submitWish = async () => {
  await formRef.value.validate()
  try {
    await createWish(form)
    ElMessage.success('发布成功')
    showDialog.value = false
    form.title = ''
    form.description = ''
    const res = await getWishList()
    wishes.value = res.data
  } catch (e) {
    // ignore
  }
}

onMounted(async () => {
  const res = await getWishList()
  wishes.value = res.data
})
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
.toolbar {
  margin-bottom: 24px;
}
.add-btn {
  border-radius: 12px;
  padding: 10px 24px;
  font-weight: 600;
  background: linear-gradient(135deg, #ff6b6b 0%, #feca57 100%);
  border: none;
  box-shadow: 0 8px 24px rgba(255,107,107,0.35);
}
.wish-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(340px, 1fr));
  gap: 20px;
}
.wish-card {
  background: white;
  border-radius: 20px;
  padding: 24px;
  box-shadow: 0 4px 16px rgba(0,0,0,0.06);
  display: flex;
  flex-direction: column;
  gap: 16px;
  transition: all 0.3s;
  border: 1px solid rgba(0,0,0,0.04);
}
.wish-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 16px 40px rgba(0,0,0,0.1);
}
.wish-icon {
  width: 48px;
  height: 48px;
  border-radius: 14px;
  background: linear-gradient(135deg, #fff8e1 0%, #fff 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  border: 1px solid #ffe0b2;
}
.wish-meta {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 8px;
}
.wish-time {
  color: #bbb;
  font-size: 12px;
}
.wish-title {
  font-size: 18px;
  font-weight: 700;
  color: #1a1a2e;
  margin-bottom: 8px;
}
.wish-desc {
  color: #666;
  font-size: 14px;
  line-height: 1.6;
  flex: 1;
}
.like-btn {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 8px 16px;
  border-radius: 20px;
  border: 2px solid #e0e0e0;
  background: white;
  cursor: pointer;
  font-size: 14px;
  font-weight: 600;
  color: #666;
  transition: all 0.3s;
}
.like-btn:hover {
  border-color: #ffa726;
  background: #fff8e1;
  color: #f57c00;
}
.like-btn.active {
  border-color: #ffa726;
  background: #fff8e1;
  color: #f57c00;
}

@media (max-width: 768px) {
  .wish-grid {
    grid-template-columns: 1fr;
  }
}
</style>
