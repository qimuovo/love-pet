<template>
  <div class="pets-showcase">
    <div class="container">
      <div class="page-header">
        <h1>🐱 萌宠展示</h1>
        <p>分享您的萌宠，欣赏其他用户的萌宠</p>
        <a-button type="primary" size="large" @click="showPublishModal">
          📸 分享我的萌宠
        </a-button>
      </div>

      <a-row :gutter="24">
        <a-col :span="18">
          <!-- 筛选和搜索 -->
          <a-card class="filter-card">
            <a-row :gutter="16" align="middle">
              <a-col :span="6">
                <a-select v-model:value="filterCategory" placeholder="选择分类" style="width: 100%">
                  <a-select-option value="">全部分类</a-select-option>
                  <a-select-option value="cat">🐱 猫咪</a-select-option>
                  <a-select-option value="dog">🐶 狗狗</a-select-option>
                  <a-select-option value="bird">🐦 鸟类</a-select-option>
                  <a-select-option value="fish">🐠 鱼类</a-select-option>
                  <a-select-option value="rabbit">🐰 兔子</a-select-option>
                  <a-select-option value="hamster">🐹 仓鼠</a-select-option>
                  <a-select-option value="other">🐾 其他</a-select-option>
                </a-select>
              </a-col>
              <a-col :span="6">
                <a-select v-model:value="sortBy" placeholder="排序方式" style="width: 100%">
                  <a-select-option value="latest">最新发布</a-select-option>
                  <a-select-option value="likes">最多点赞</a-select-option>
                  <a-select-option value="hot">最热门</a-select-option>
                </a-select>
              </a-col>
              <a-col :span="12">
                <a-input-search
                    v-model:value="searchKeyword"
                    placeholder="搜索萌宠名称或介绍..."
                    @search="handleSearch"
                />
              </a-col>
            </a-row>
          </a-card>

          <!-- 萌宠展示网格 -->
          <div class="pets-grid">
            <a-card
                v-for="pet in filteredPets"
                :key="pet.id"
                hoverable
                class="pet-card"
                :body-style="{ padding: 0 }"
            >
              <div class="pet-image-container">
                <img
                    :src="pet?.avatar || (pet.photos && pet.photos.length > 0 ? pet.photos[0] : '/default-pet.jpg')"
                    :alt="pet.name"
                    class="pet-image"
                    @click="previewPetFunc(pet)"
                />
                <div class="pet-category-tag">
                  {{ getCategoryIcon(pet.category) }}
                </div>
                <div v-if="pet.isOwner" class="pet-actions-overlay">
                  <a-button type="primary" size="small" @click="editPet(pet)">
                    编辑
                  </a-button>
                  <a-button type="primary" danger size="small" @click="deletePet(pet)">
                    删除
                  </a-button>
                </div>
              </div>

              <div class="pet-info">
                <div class="pet-header">
                  <h3 class="pet-name">{{ pet.name }}</h3>
                  <div class="owner-info">
                    <a-avatar :src="pet.user.avatar" :size="24" />
                    <span class="owner-name">{{ pet.user.name }}</span>
                  </div>
                </div>

                <p class="pet-description">{{ pet.description }}</p>

                <div class="pet-stats">
                  <div class="stat-item">
                    <span class="publish-time">{{ pet.publishTime }}</span>
                  </div>
                  <div class="stat-item">
                    <a-button
                        type="text"
                        :icon="pet.isLiked ? '❤️' : '🤍'"
                        @click="toggleLike(pet)"
                        class="like-button"
                    >
                      {{ pet.likes }}
                    </a-button>
                  </div>
                </div>
              </div>
            </a-card>
          </div>

        </a-col>

        <a-col :span="6">
          <!-- 热门萌宠 -->
          <a-card title="🔥 本周热门" class="sidebar-card">
            <div class="hot-pets">
              <div
                  v-for="(pet, index) in hotPets"
                  :key="pet.id"
                  class="hot-pet-item"
                  @click="previewPetFunc(pet)"
              >
                <div class="hot-rank">{{ index + 1 }}</div>
                <img :src="pet.avatar || (pet.photos && pet.photos.length > 0 ? pet.photos[0] : '/default-pet.jpg')" :alt="pet.name" class="hot-pet-image" />
                <div class="hot-pet-info">
                  <h4>{{ pet.name }}</h4>
                  <span>{{ pet.likes }} 点赞</span>
                </div>
              </div>
            </div>
          </a-card>

          <!-- 分类统计 -->
          <a-card title="📊 分类统计" class="sidebar-card">
            <div class="category-stats">
              <div
                  v-for="stat in categoryStats"
                  :key="stat.category"
                  class="category-stat-item"
                  @click="filterByCategory(stat.category)"
              >
                <div class="category-icon">{{ getCategoryIcon(stat.category) }}</div>
                <div class="category-info">
                  <span class="category-name">{{ getCategoryName(stat.category) }}</span>
                  <span class="category-count">{{ stat.count }} 只</span>
                </div>
              </div>
            </div>
          </a-card>

          <!-- 今日数据 -->
          <a-card title="📈 今日数据" class="sidebar-card">
            <div class="daily-stats">
              <div class="stat-item">
                <div class="stat-number">{{ dailyStats.newPets }}</div>
                <div class="stat-label">新萌宠</div>
              </div>
              <div class="stat-item">
                <div class="stat-number">{{ dailyStats.totalLikes }}</div>
                <div class="stat-label">总点赞</div>
              </div>
              <div class="stat-item">
                <div class="stat-number">{{ dailyStats.activeUsers }}</div>
                <div class="stat-label">活跃用户</div>
              </div>
              <div class="stat-item">
                <div class="stat-number">{{ dailyStats.totalPets }}</div>
                <div class="stat-label">萌宠总数</div>
              </div>
            </div>
          </a-card>
        </a-col>
      </a-row>
    </div>

    <!-- 发布/编辑萌宠对话框 -->
    <a-modal
        v-model:open="publishModalVisible"
        :title="editingPet ? '编辑萌宠' : '分享萌宠'"
        width="600px"
        @ok="handlePublish"
        @cancel="handleCancel"
        :confirm-loading="publishing"
    >
      <a-form :model="petForm" layout="vertical" ref="petFormRef">
        <a-form-item
            label="宠物名称"
            name="name"
            :rules="[{ required: true, message: '请输入宠物名称' }]"
        >
          <a-input
              v-model:value="petForm.name"
              placeholder="给您的萌宠起个可爱的名字..."
              :maxlength="20"
          />
        </a-form-item>

        <a-form-item
            label="宠物分类"
            name="category"
            :rules="[{ required: true, message: '请选择宠物分类' }]"
        >
          <a-select v-model:value="petForm.category" placeholder="选择宠物分类">
            <a-select-option value="cat">🐱 猫咪</a-select-option>
            <a-select-option value="dog">🐶 狗狗</a-select-option>
            <a-select-option value="bird">🐦 鸟类</a-select-option>
            <a-select-option value="fish">🐠 鱼类</a-select-option>
            <a-select-option value="rabbit">🐰 兔子</a-select-option>
            <a-select-option value="hamster">🐹 仓鼠</a-select-option>
            <a-select-option value="other">🐾 其他</a-select-option>
          </a-select>
        </a-form-item>

        <a-form-item
            label="宠物介绍"
            name="description"
            :rules="[{ required: true, message: '请输入宠物介绍' }]"
        >
          <a-textarea
              v-model:value="petForm.description"
              placeholder="介绍一下您的萌宠吧，比如性格、爱好、有趣的故事..."
              :rows="4"
              :maxlength="200"
          />
        </a-form-item>

        <a-form-item
            label="宠物照片"
            name="photos"
            :rules="[{ required: true, message: '请上传至少一张照片' }]"
        >
          <a-upload
              v-model:file-list="fileList"
              list-type="picture-card"
              :before-upload="beforeUpload"
              @preview="handlePreview"
              @remove="handleRemove"
          >
            <div v-if="fileList.length < 4">
              <plus-outlined />
              <div style="margin-top: 8px">上传照片</div>
            </div>
          </a-upload>
          <div class="upload-tip">
            最多上传6张照片，支持 JPG、PNG 格式，单张不超过 5MB
          </div>
        </a-form-item>
      </a-form>
    </a-modal>

    <!-- 萌宠详情预览对话框 -->
    <a-modal
        v-model:open="previewModalVisible"
        :title="previewPet?.name"
        width="800px"
        :footer="null"
    >
      <div v-if="previewPet" class="pet-preview">
        <div class="preview-images">
          <a-carousel autoplay>
            <div v-for="photo in previewPet.photos" :key="photo">
              <img :src="photo" :alt="previewPet.name" class="preview-image" />
            </div>
          </a-carousel>
        </div>

        <div class="preview-info">
          <div class="preview-header">
            <h2>{{ previewPet.name }}</h2>
            <a-tag :color="getCategoryColor(previewPet.category)">
              {{ getCategoryIcon(previewPet.category) }} {{ getCategoryName(previewPet.category) }}
            </a-tag>
          </div>

          <div class="preview-owner">
            <a-avatar :src="previewPet.user.avatar" :size="32" />
            <span>{{ previewPet.user.name }}</span>
            <span class="preview-time">{{ previewPet.publishTime }}</span>
          </div>

          <p class="preview-description">{{ previewPet.description }}</p>

          <div class="preview-actions">
            <a-button
                type="primary"
                :icon="previewPet.isLiked ? '❤️' : '🤍'"
                @click="toggleLike(previewPet)"
            >
              {{ previewPet.isLiked ? '已点赞' : '点赞' }} ({{ previewPet.likes }})
            </a-button>
          </div>
        </div>
      </div>
    </a-modal>

    <!-- 图片预览 -->
    <a-modal
        v-model:open="imagePreviewVisible"
        :footer="null"
        width="auto"
        centered
    >
      <img :src="previewImageUrl" style="width: 100%; max-width: 600px;" />
    </a-modal>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { PlusOutlined } from '@ant-design/icons-vue'
import { message } from 'ant-design-vue'
import {testUploadFileUsingPost} from "@/api/fileController.js";
import {
  addPetUsingPost,
  deletePetUsingPost,
  listPetVOByPageUsingPost,
  updatePetUsingPost,
  getPetVOByIdUsingGet
} from "@/api/petController.js";
import {getAllBreedsUsingGet} from "@/api/breedController.js";

// 响应式数据
const filterCategory = ref('')
const sortBy = ref('latest')
const searchKeyword = ref('')
const publishModalVisible = ref(false)
const previewModalVisible = ref(false)
const imagePreviewVisible = ref(false)
const previewImageUrl = ref('')
const publishing = ref(false)
const loading = ref(false)
const hasMore = ref(true)
const editingPet = ref(null)
const previewPet = ref(null)
const petFormRef = ref()

// 表单数据
const petForm = ref({
  name: '',
  category: '',
  description: '',
  photos: []
})

// 数据
const petsData = ref([])
const breedsData = ref([])

const hotPets = ref([
  {
    id: 2,
    name: ' 布偶',
    photos: ['https://pic2.zhimg.com/v2-db5864a83160f1700fee6d4da08eb32d_r.jpg?source=1940ef5c'],
    likes: 234
  },
  {
    id: 1,
    name: '小橘',
    photos: ['https://pic4.zhimg.com/v2-ec49a422d44005eadeab85124bc409a7_r.jpg?source=1940ef5c'],
    likes: 156
  },
  {
    id: 5,
    name: '小雪',
    photos: ['https://qimuovo-picgo.oss-cn-guangzhou.aliyuncs.com/note/R.jpg'],
    likes: 123
  }
])

const categoryStats = ref([
  { category: 'cat', count: 156 },
  { category: 'dog', count: 134 },
  { category: 'bird', count: 45 },
  { category: 'fish', count: 67 },
  { category: 'rabbit', count: 23 },
  { category: 'hamster', count: 34 },
  { category: 'other', count: 12 }
])

const dailyStats = ref({
  newPets: 12,
  totalLikes: 456,
  activeUsers: 89,
  totalPets: 471
})

// 计算属性
const filteredPets = computed(() => {
  let filtered = petsData.value.filter(pet => {
    const categoryMatch = !filterCategory.value || pet.category === filterCategory.value
    const keywordMatch = !searchKeyword.value ||
        pet.name.toLowerCase().includes(searchKeyword.value.toLowerCase()) ||
        pet.description.toLowerCase().includes(searchKeyword.value.toLowerCase())

    return categoryMatch && keywordMatch
  })

  // 排序
  switch (sortBy.value) {
    case 'likes':
      filtered.sort((a, b) => b.likes - a.likes)
      break
    case 'hot':
      filtered.sort((a, b) => (b.likes * 2 + Math.random() * 100) - (a.likes * 2 + Math.random() * 100))
      break
    default: // latest
      filtered.sort((a, b) => b.id - a.id)
  }

  return filtered
})

// 方法
const getCategoryIcon = (category) => {
  const iconMap = {
    cat: '🐱',
    dog: '🐶',
    bird: '🐦',
    fish: '🐠',
    rabbit: '🐰',
    hamster: '🐹',
    other: '🐾'
  }
  return iconMap[category] || '🐾'
}

const getCategoryName = (category) => {
  const nameMap = {
    cat: '猫咪',
    dog: '狗狗',
    bird: '鸟类',
    fish: '鱼类',
    rabbit: '兔子',
    hamster: '仓鼠',
    other: '其他'
  }
  return nameMap[category] || '其他'
}

const getCategoryColor = (category) => {
  const colorMap = {
    cat: 'orange',
    dog: 'blue',
    bird: 'green',
    fish: 'cyan',
    rabbit: 'purple',
    hamster: 'pink',
    other: 'default'
  }
  return colorMap[category] || 'default'
}

const showPublishModal = () => {
  editingPet.value = null
  resetForm()
  publishModalVisible.value = true
}

const editPet = (pet) => {
  editingPet.value = pet
  
  // 设置 fileList 用于显示
  fileList.value = pet.photos.map((url, index) => ({
    uid: index,
    name: `photo-${index}`,
    status: 'done',
    url: url
  }))
  
  // 设置 petForm，photos 直接存储 URL 数组
  petForm.value = {
    name: pet.name,
    category: pet.category,
    description: pet.description,
    photos: pet.photos.filter(url => url) // 直接存储 URL 字符串数组
  }
  
  publishModalVisible.value = true
}

const deletePet = async (pet) => {
  try {
    const res = await deletePetUsingPost({ id: pet.id })
    if (res.data.code === 0) {
      message.success('删除成功')
      await loadPets() // 重新加载数据
    } else {
      message.error(res.data.message || '删除失败')
    }
  } catch (error) {
    message.error('删除失败')
    console.error(error)
  }
}

const resetForm = () => {
  petForm.value = {
    name: '',
    category: '',
    description: '',
    photos: []
  }
  fileList.value = []
}

const fileList = ref([])

const beforeUpload = async (file) => {
  const isImage = file.type.startsWith('image/')
  if (!isImage) {
    message.error('只能上传图片文件!')
    return false
  }

  const isLt5M = file.size / 1024 / 1024 < 5
  if (!isLt5M) {
    message.error('图片大小不能超过 5MB!')
    return false
  }

  try {
    const res = await testUploadFileUsingPost({}, file)
    if (res.data.code === 0 && res.data.data) {
      // 只添加后端返回的 URL，不保留原始 base64
      fileList.value.push({
        uid: file.uid,
        name: file.name,
        status: 'done',
        url: res.data.data
      })

      // 同步保存到 petForm.photos（直接存储 url 字符串）
      petForm.value.photos = fileList.value.map(f => f.url).filter(url => url)

      message.success('上传成功')
    } else {
      message.error('上传失败: ' + (res.data.message || '未知错误'))
    }
  } catch (e) {
    message.error('上传异常')
    console.error(e)
  }

  return false // 阻止自动上传
}

const handleRemove = (file) => {
  fileList.value = fileList.value.filter(item => item.uid !== file.uid)
  petForm.value.photos = fileList.value.map(f => f.url).filter(url => url)
}


const handlePreview = (file) => {
  previewImageUrl.value = file.url || file.preview
  imagePreviewVisible.value = true
}

const handlePublish = async () => {
  try {
    await petFormRef.value.validate()

    if (petForm.value.photos.length === 0) {
      message.error('请至少上传一张照片')
      return
    }

    publishing.value = true

    // petForm.value.photos 现在直接存储 URL 字符串数组
    const photos = petForm.value.photos.filter(url => url && url.trim() !== '')
    
    if (photos.length === 0) {
      message.error('请至少上传一张有效照片')
      publishing.value = false
      return
    }
    
    if (editingPet.value) {
      // 编辑模式
      const res = await updatePetUsingPost({
        id: editingPet.value.id,
        name: petForm.value.name,
        description: petForm.value.description,
        photos: photos
      })
      
      if (res.data.code === 0) {
        message.success('编辑成功，等待审核')
        await loadPets()
      } else {
        message.error(res.data.message || '编辑失败')
      }
    } else {
      // 新增模式
      const res = await addPetUsingPost({
        name: petForm.value.name,
        description: petForm.value.description,
        photos: photos
      })
      
      if (res.data.code === 0) {
        message.success('发布成功，等待审核')
        await loadPets()
      } else {
        message.error(res.data.message || '发布失败')
      }
    }

    publishing.value = false
    publishModalVisible.value = false
    resetForm()
    fileList.value = []
  } catch (error) {
    publishing.value = false
    message.error('操作失败')
    console.error(error)
  }
}

const handleCancel = () => {
  publishModalVisible.value = false
  resetForm()
}

const toggleLike = (pet) => {
  pet.isLiked = !pet.isLiked
  pet.likes += pet.isLiked ? 1 : -1
}

const previewPetFunc = (pet) => {
  previewPet.value = { ...pet }
  previewModalVisible.value = true
}

const filterByCategory = (category) => {
  filterCategory.value = category
}

const handleSearch = () => {
  // 搜索逻辑已在computed中处理
}

const loadMore = () => {
  loading.value = true
  // 模拟加载更多
  setTimeout(() => {
    loading.value = false
    hasMore.value = false
  }, 1000)
}

// 数据加载方法
const loadPets = async () => {
  try {
    loading.value = true
    const res = await listPetVOByPageUsingPost({
      current: 1,
      pageSize: 20,
      status: 'approved'
    })
    if (res.data.code === 0) {
      petsData.value = res.data.data.records || []
    } else {
      message.error(res.data.message || '加载失败')
    }
  } catch (error) {
    message.error('加载失败')
    console.error(error)
  } finally {
    loading.value = false
  }
}

const loadBreeds = async () => {
  try {
    const res = await getAllBreedsUsingGet()
    if (res.data.code === 0) {
      breedsData.value = res.data.data.records || []
    }
  } catch (error) {
    console.error('加载品种数据失败:', error)
  }
}

onMounted(() => {
  loadPets()
  loadBreeds()
})
</script>

<style scoped>
.pets-showcase {
  padding: 24px;
  background: #f0f2f5;
  min-height: 100vh;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
}

.page-header {
  text-align: center;
  margin-bottom: 32px;
  padding: 32px 0;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.page-header h1 {
  font-size: 32px;
  margin-bottom: 8px;
  color: #333;
}

.page-header p {
  font-size: 16px;
  color: #666;
  margin-bottom: 24px;
}

.filter-card {
  margin-bottom: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.pets-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
  margin-bottom: 32px;
}

.pet-card {
  border-radius: 12px;
  overflow: hidden;
  transition: all 0.3s;
  position: relative;
}

.pet-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.15);
}

.pet-image-container {
  position: relative;
  height: 200px;
  overflow: hidden;
}

.pet-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  cursor: pointer;
  transition: transform 0.3s;
}

.pet-image:hover {
  transform: scale(1.05);
}

.pet-category-tag {
  position: absolute;
  top: 8px;
  left: 8px;
  background: rgba(255,255,255,0.9);
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 14px;
  backdrop-filter: blur(4px);
}

.pet-actions-overlay {
  position: absolute;
  top: 8px;
  right: 8px;
  display: flex;
  gap: 8px;
  opacity: 0;
  transition: opacity 0.3s;
}

.pet-card:hover .pet-actions-overlay {
  opacity: 1;
}

.pet-info {
  padding: 16px;
}

.pet-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.pet-name {
  margin: 0;
  font-size: 18px;
  color: #333;
  font-weight: bold;
}

.owner-info {
  display: flex;
  align-items: center;
  gap: 6px;
}

.owner-name {
  font-size: 12px;
  color: #666;
}

.pet-description {
  color: #666;
  line-height: 1.5;
  margin-bottom: 12px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.pet-stats {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.publish-time {
  font-size: 12px;
  color: #999;
}

.like-button {
  padding: 0;
  height: auto;
  color: #666;
}

.load-more {
  text-align: center;
  margin-top: 32px;
}

.sidebar-card {
  margin-bottom: 16px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.hot-pets {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.hot-pet-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 8px;
  border-radius: 6px;
  cursor: pointer;
  transition: background 0.3s;
}

.hot-pet-item:hover {
  background: #f5f5f5;
}

.hot-rank {
  width: 24px;
  height: 24px;
  background: #ff4d4f;
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-weight: bold;
}

.hot-pet-image {
  width: 40px;
  height: 40px;
  border-radius: 6px;
  object-fit: cover;
}

.hot-pet-info {
  flex: 1;
}

.hot-pet-info h4 {
  margin: 0 0 4px 0;
  font-size: 14px;
  color: #333;
}

.hot-pet-info span {
  font-size: 12px;
  color: #999;
}

.category-stats {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.category-stat-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 8px;
  border-radius: 6px;
  cursor: pointer;
  transition: background 0.3s;
}

.category-stat-item:hover {
  background: #f5f5f5;
}

.category-icon {
  font-size: 20px;
}

.category-info {
  flex: 1;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.category-name {
  font-size: 14px;
  color: #333;
}

.category-count {
  font-size: 12px;
  color: #999;
}

.daily-stats {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
}

.stat-item {
  text-align: center;
  padding: 16px;
  background: #f5f5f5;
  border-radius: 8px;
}

.stat-number {
  font-size: 24px;
  font-weight: bold;
  color: #1890ff;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 12px;
  color: #666;
}

.upload-tip {
  font-size: 12px;
  color: #999;
  margin-top: 8px;
}

.pet-preview {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.preview-images {
  width: 100%;
}

.preview-image {
  width: 100%;
  height: 400px;
  object-fit: cover;
  border-radius: 8px;
}

.preview-info {
  padding: 16px 0;
}

.preview-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.preview-header h2 {
  margin: 0;
  color: #333;
}

.preview-owner {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 16px;
  color: #666;
}

.preview-time {
  margin-left: auto;
  font-size: 12px;
  color: #999;
}

.preview-description {
  color: #666;
  line-height: 1.6;
  margin-bottom: 16px;
}

.preview-actions {
  text-align: center;
}
</style>