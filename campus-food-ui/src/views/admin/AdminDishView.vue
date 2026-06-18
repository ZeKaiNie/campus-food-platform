<template>
  <Layout>
    <div class="page-hero">
      <h1>菜品管理</h1>
      <p>管理四川轻化工大学三大食堂的菜品信息</p>
    </div>
    <div class="toolbar">
      <div class="filter-group">
        <el-radio-group v-model="activeCanteen" size="small" @change="fetchData">
          <el-radio-button label="">全部食堂</el-radio-button>
          <el-radio-button label="器美食堂">器美食堂</el-radio-button>
          <el-radio-button label="令雅食堂">令雅食堂</el-radio-button>
          <el-radio-button label="品正食堂">品正食堂</el-radio-button>
        </el-radio-group>
      </div>
      <el-button type="primary" :icon="Plus" @click="openDialog()" class="add-btn">新增菜品</el-button>
    </div>
    <div class="table-card">
      <el-table :data="dishes" v-loading="loading" stripe style="border-radius: 16px; overflow: hidden">
        <el-table-column type="index" width="50" />
        <el-table-column label="菜品图片" width="100">
          <template #default="{ row }">
            <el-image :src="row.imageUrl" style="width: 56px; height: 56px; border-radius: 12px" fit="cover">
              <template #error>
                <div style="width:56px;height:56px;background:#f5f5f5;border-radius:12px;display:flex;align-items:center;justify-content:center;font-size:20px;color:#ccc">
                  <el-icon><Dish /></el-icon>
                </div>
              </template>
            </el-image>
          </template>
        </el-table-column>
        <el-table-column prop="name" label="名称" min-width="120" />
        <el-table-column prop="canteen" label="所属食堂" width="120">
          <template #default="{ row }">
            <el-tag :type="getCanteenType(row.canteen)" size="small" effect="light" round>{{ row.canteen }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="price" label="价格" width="90">
          <template #default="{ row }">
            <span style="color: #ff6b6b; font-weight: bold; font-size: 16px">¥{{ row.price }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="简介" min-width="180" show-overflow-tooltip />
        <el-table-column prop="likeCount" label="点赞" width="80" />
        <el-table-column prop="dislikeCount" label="点踩" width="80" />
        <el-table-column prop="hotScore" label="热度" width="90">
          <template #default="{ row }">
            <el-tag :type="row.hotScore > 50 ? 'danger' : 'info'" size="small" effect="dark">{{ row.hotScore }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="140" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" :icon="Edit" circle size="small" @click="openDialog(row)" />
            <el-button type="danger" :icon="Delete" circle size="small" @click="handleDelete(row)" />
          </template>
        </el-table-column>
      </el-table>
    </div>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑菜品' : '新增菜品'" width="520px" :close-on-click-modal="false">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="90px">
        <el-form-item label="菜品名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入菜品名称" />
        </el-form-item>
        <el-form-item label="所属食堂" prop="canteen">
          <el-select v-model="form.canteen" placeholder="选择食堂" style="width: 100%">
            <el-option label="器美食堂" value="器美食堂" />
            <el-option label="令雅食堂" value="令雅食堂" />
            <el-option label="品正食堂" value="品正食堂" />
          </el-select>
        </el-form-item>
        <el-form-item label="价格" prop="price">
          <el-input-number v-model="form.price" :min="0" :precision="2" style="width: 100%" placeholder="0.00" />
        </el-form-item>
        <el-form-item label="简介" prop="description">
          <el-input v-model="form.description" type="textarea" :rows="3" placeholder="描述菜品特色..." />
        </el-form-item>
        <el-form-item label="菜品图片" prop="imageUrl">
          <div class="upload-row">
            <div class="upload-preview" v-if="form.imageUrl">
              <el-image :src="form.imageUrl" style="width:100px;height:80px;border-radius:8px" fit="cover" />
              <el-button type="danger" :icon="Delete" circle size="small" class="clear-img" @click="form.imageUrl = ''" />
            </div>
            <el-upload
              v-if="!form.imageUrl"
              :action="uploadAction"
              :headers="uploadHeaders"
              :show-file-list="false"
              :on-success="handleUploadSuccess"
              :on-error="handleUploadError"
              :before-upload="beforeUpload"
              accept="image/*"
              class="upload-btn"
            >
              <el-button type="primary" plain :loading="uploading">
                <el-icon><Upload /></el-icon> 上传图片
              </el-button>
            </el-upload>
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确定</el-button>
      </template>
    </el-dialog>
  </Layout>
</template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import Layout from '../../components/Layout.vue'
import { getDishList, createDish, updateDish, deleteDish } from '../../api'
import { getCanteenType } from '../../utils/helpers'
import { useUserStore } from '../../stores/user'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Edit, Delete, Upload } from '@element-plus/icons-vue'

const userStore = useUserStore()
const dishes = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const activeCanteen = ref('')
const formRef = ref()
const uploading = ref(false)
const form = reactive({ id: null, name: '', price: 0, description: '', imageUrl: '', canteen: '器美食堂' })

const uploadAction = computed(() => {
  const base = import.meta.env.DEV ? '/api' : 'https://rat-games-isle-cemetery.trycloudflare.com/api'
  return base + '/upload'
})

const uploadHeaders = computed(() => ({
  Authorization: 'Bearer ' + userStore.token
}))

const rules = {
  name: [{ required: true, message: '请输入名称', trigger: 'blur' }],
  canteen: [{ required: true, message: '请选择食堂', trigger: 'change' }],
  price: [{ required: true, message: '请输入价格', trigger: 'blur' }],
  description: [{ required: true, message: '请输入简介', trigger: 'blur' }]
}

const fetchData = async () => {
  loading.value = true
  const res = await getDishList(activeCanteen.value ? { canteen: activeCanteen.value } : {})
  dishes.value = res.data
  loading.value = false
}

const openDialog = (row) => {
  if (row) {
    isEdit.value = true
    Object.assign(form, { id: row.id, name: row.name, price: row.price, description: row.description, imageUrl: row.imageUrl, canteen: row.canteen })
  } else {
    isEdit.value = false
    Object.assign(form, { id: null, name: '', price: 0, description: '', imageUrl: '', canteen: '器美食堂' })
  }
  dialogVisible.value = true
}

const beforeUpload = (file) => {
  const isImage = file.type.startsWith('image/')
  const isLt5M = file.size / 1024 / 1024 < 5
  if (!isImage) {
    ElMessage.error('只能上传图片文件')
    return false
  }
  if (!isLt5M) {
    ElMessage.error('图片大小不能超过 5MB')
    return false
  }
  return true
}

const handleUploadSuccess = (response) => {
  uploading.value = false
  if (response.code === 200) {
    form.imageUrl = response.data.url
    ElMessage.success('上传成功')
  } else {
    ElMessage.error(response.message || '上传失败')
  }
}

const handleUploadError = () => {
  uploading.value = false
  ElMessage.error('上传失败，请检查网络')
}

const submitForm = async () => {
  await formRef.value.validate()
  if (isEdit.value) {
    await updateDish(form.id, form)
    ElMessage.success('更新成功')
  } else {
    await createDish(form)
    ElMessage.success('添加成功')
  }
  dialogVisible.value = false
  fetchData()
}

const handleDelete = (row) => {
  ElMessageBox.confirm(`确定删除菜品 "${row.name}" 吗？`, '提示', {
    type: 'warning'
  }).then(async () => {
    await deleteDish(row.id)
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
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  flex-wrap: wrap;
  gap: 12px;
}
.add-btn {
  border-radius: 12px;
  padding: 10px 24px;
  font-weight: 600;
  background: linear-gradient(135deg, #ff6b6b 0%, #feca57 100%);
  border: none;
  box-shadow: 0 8px 24px rgba(255,107,107,0.35);
}
.table-card {
  background: white;
  border-radius: 20px;
  padding: 4px;
  box-shadow: 0 8px 32px rgba(0,0,0,0.06);
  overflow-x: auto;
}
.upload-row {
  display: flex;
  align-items: center;
  gap: 12px;
}
.upload-preview {
  position: relative;
  display: inline-block;
}
.clear-img {
  position: absolute;
  top: -8px;
  right: -8px;
}

@media (max-width: 768px) {
  .toolbar {
    flex-direction: column;
    align-items: flex-start;
  }
}
</style>
