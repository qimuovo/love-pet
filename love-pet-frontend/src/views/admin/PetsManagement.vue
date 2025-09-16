<template>
  <div class="pets-management">
    <div class="page-header">
      <h2>萌宠管理</h2>
      <div class="header-actions">
        <a-space>
          <a-select
            v-model:value="filterStatus"
            placeholder="审核状态"
            style="width: 120px"
            @change="handleFilterChange"
          >
            <a-select-option value="">全部状态</a-select-option>
            <a-select-option value="pending">待审核</a-select-option>
            <a-select-option value="approved">已通过</a-select-option>
            <a-select-option value="rejected">已拒绝</a-select-option>
          </a-select>
          <a-select
            v-model:value="filterCategory"
            placeholder="宠物类型"
            style="width: 120px"
            @change="handleFilterChange"
          >
            <a-select-option value="">全部类型</a-select-option>
            <a-select-option value="cat">猫咪</a-select-option>
            <a-select-option value="dog">狗狗</a-select-option>
            <a-select-option value="bird">鸟类</a-select-option>
            <a-select-option value="fish">鱼类</a-select-option>
            <a-select-option value="rabbit">兔子</a-select-option>
            <a-select-option value="hamster">仓鼠</a-select-option>
            <a-select-option value="other">其他</a-select-option>
          </a-select>
          <a-input-search
            v-model:value="searchKeyword"
            placeholder="搜索宠物名称"
            style="width: 200px"
            @search="handleSearch"
          />
        </a-space>
      </div>
    </div>

    <a-table
      :columns="columns"
      :data-source="petsData"
      :pagination="pagination"
      :loading="loading"
      @change="handleTableChange"
      rowKey="id"
    >
          <img :src="reviewPet.avatar || (reviewPet.photos && reviewPet.photos.length > 0 ? reviewPet.photos[0] : '/default-pet.jpg')" :alt="reviewPet.name" class="review-pet-avatar" />
=======
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'avatar'">
          <img :src="record.avatar || (record.photos && record.photos.length > 0 ? record.photos[0] : '/default-pet.jpg')" :alt="record.name" class="pet-avatar" />
        </template>
        <template v-if="column.key === 'category'">
          <a-tag :color="getCategoryColor(record.category)">
            {{ getCategoryIcon(record.category) }} {{ getCategoryName(record.category) }}
          </a-tag>
        </template>
        <template v-if="column.key === 'gender'">
          <a-tag :color="record.gender === 1 ? 'blue' : 'pink'">
            {{ record.genderText }}
          </a-tag>
        </template>
        <template v-if="column.key === 'status'">
          <a-tag :color="getStatusColor(record.status)">
            {{ record.statusText }}
          </a-tag>
        </template>
        <template v-if="column.key === 'user'">
          <div class="user-info">
            <a-avatar :src="record.user?.avatar" :size="24" />
            <span class="user-name">{{ record.user?.userName }}</span>
          </div>
        </template>
        <template v-if="column.key === 'action'">
          <a-space>
            <a-button type="primary" size="small" @click="showDetailModal(record)">
              <EyeOutlined /> 详情
            </a-button>
            <a-button 
              v-if="record.status === 'pending'" 
              type="primary" 
              size="small" 
              @click="showReviewModal(record)"
            >
              <CheckOutlined /> 审核
            </a-button>
            <a-popconfirm
              title="确定要删除这个萌宠吗？"
              ok-text="确定"
              cancel-text="取消"
              @confirm="handleDelete(record.id)"
            >
              <a-button type="primary" danger size="small">
                <DeleteOutlined /> 删除
              </a-button>
            </a-popconfirm>
          </a-space>
        </template>
      </template>
=======
          <img :src="reviewPet.avatar || (reviewPet.photos && reviewPet.photos.length > 0 ? reviewPet.photos[0] : '/default-pet.jpg')" :alt="reviewPet.name" class="review-pet-avatar" />
        <template v-if="column.key === 'category'">
          <a-tag :color="getCategoryColor(record.category)">
            {{ getCategoryIcon(record.category) }} {{ getCategoryName(record.category) }}
          </a-tag>
        </template>
        <template v-if="column.key === 'gender'">
          <a-tag :color="record.gender === 1 ? 'blue' : 'pink'">
            {{ record.genderText }}
          </a-tag>
        </template>
        <template v-if="column.key === 'status'">
          <a-tag :color="getStatusColor(record.status)">
            {{ record.statusText }}
          </a-tag>
        </template>
        <template v-if="column.key === 'user'">
          <div class="user-info">
            <a-avatar :src="record.user?.avatar" :size="24" />
            <span class="user-name">{{ record.user?.userName }}</span>
          </div>
        </template>
        <template v-if="column.key === 'action'">
          <a-space>
            <a-button type="primary" size="small" @click="showDetailModal(record)">
              <EyeOutlined /> 详情
            </a-button>
            <a-button 
              v-if="record.status === 'pending'" 
              type="primary" 
              size="small" 
              @click="showReviewModal(record)"
            >
              <CheckOutlined /> 审核
            </a-button>
            <a-popconfirm
              title="确定要删除这个萌宠吗？"
              ok-text="确定"
              cancel-text="取消"
              @confirm="handleDelete(record.id)"
            >
              <a-button type="primary" danger size="small">
                <DeleteOutlined /> 删除
              </a-button>
            </a-popconfirm>
          </a-space>
        </template>
    </a-table>

    <!-- 萌宠详情模态框 -->
    <a-modal
      title="萌宠详情"
      :visible="detailModalVisible"
      @cancel="detailModalVisible = false"
      :footer="null"
      width="800px"
    >
      <div v-if="selectedPet" class="pet-detail">
        <a-row :gutter="24">
          <a-col :span="10">
            <div class="pet-photos">
              <a-carousel autoplay v-if="selectedPet.photos && selectedPet.photos.length > 0">
                <div v-for="photo in selectedPet.photos" :key="photo">
                  <img :src="photo" :alt="selectedPet.name" class="detail-photo" />
                </div>
              </a-carousel>
              <img v-else :src="selectedPet.avatar" :alt="selectedPet.name" class="detail-photo" />
            </div>
          </a-col>
          <a-col :span="14">
            <a-descriptions :column="1" bordered size="small">
              <a-descriptions-item label="宠物名称">{{ selectedPet.name }}</a-descriptions-item>
              <a-descriptions-item label="品种">{{ selectedPet.breedName || '未知' }}</a-descriptions-item>
              <a-descriptions-item label="类型">
                {{ getCategoryIcon(selectedPet.category) }} {{ getCategoryName(selectedPet.category) }}
              </a-descriptions-item>
              <a-descriptions-item label="年龄">{{ selectedPet.age || '未知' }}岁</a-descriptions-item>
              <a-descriptions-item label="性别">{{ selectedPet.genderText }}</a-descriptions-item>
              <a-descriptions-item label="状态">
                <a-tag :color="getStatusColor(selectedPet.status)">
                  {{ selectedPet.statusText }}
                </a-tag>
              </a-descriptions-item>
              <a-descriptions-item label="浏览量">{{ selectedPet.views || 0 }}</a-descriptions-item>
              <a-descriptions-item label="发布者">{{ selectedPet.user?.userName }}</a-descriptions-item>
              <a-descriptions-item label="发布时间">{{ selectedPet.createTime }}</a-descriptions-item>
            </a-descriptions>
          </a-col>
        </a-row>

        <a-divider />

        <div class="detail-content">
          <h3>宠物简介</h3>
          <p>{{ selectedPet.description }}</p>
        </div>
      </div>
    </a-modal>

    <!-- 审核模态框 -->
    <a-modal
      title="审核萌宠"
      :visible="reviewModalVisible"
      @ok="handleReview"
      @cancel="reviewModalVisible = false"
      :confirmLoading="reviewLoading"
    >
      <div v-if="reviewPet">
        <div class="review-pet-info">
          <img :src="reviewPet.avatar || (reviewPet.photos && reviewPet.photos.length > 0 ? reviewPet.photos[0] : '/default-pet.jpg')" :alt="reviewPet.name" class="review-pet-avatar" />
          <div class="review-pet-details">
            <h3>{{ reviewPet.name }}</h3>
            <p>{{ reviewPet.description }}</p>
          </div>
        </div>
        
        <a-divider />
        
        <a-form layout="vertical">
          <a-form-item label="审核结果" required>
            <a-radio-group v-model:value="reviewForm.status">
              <a-radio value="approved">通过</a-radio>
              <a-radio value="rejected">拒绝</a-radio>
            </a-radio-group>
          </a-form-item>
          <a-form-item label="审核意见">
            <a-textarea 
              v-model:value="reviewForm.reviewMessage" 
              placeholder="请输入审核意见（可选）"
              :rows="3"
            />
          </a-form-item>
        </a-form>
      </div>
    </a-modal>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { message } from 'ant-design-vue'
import { EyeOutlined, CheckOutlined, DeleteOutlined } from '@ant-design/icons-vue'
import {
  listPetVOByPageAdminUsingPost,
  reviewPetUsingPost,
  deletePetAdminUsingPost
} from "@/api/petController.js";

const columns = [
  {
    title: 'ID',
    dataIndex: 'id',
    key: 'id',
    width: 60
  },
  {
    title: '头像',
    dataIndex: 'avatar',
    key: 'avatar',
    width: 80
  },
  {
    title: '宠物名称',
    dataIndex: 'name',
    key: 'name'
  },
  {
    title: '类型',
    dataIndex: 'category',
    key: 'category',
    width: 100
  },
  {
    title: '性别',
    dataIndex: 'gender',
    key: 'gender',
    width: 80
  },
  {
    title: '状态',
    dataIndex: 'status',
    key: 'status',
    width: 100
  },
  {
    title: '浏览量',
    dataIndex: 'views',
    key: 'views',
    width: 80
  },
  {
    title: '发布者',
    dataIndex: 'user',
    key: 'user',
    width: 120
  },
  {
    title: '发布时间',
    dataIndex: 'createTime',
    key: 'createTime',
    width: 150
  },
  {
    title: '操作',
    key: 'action',
    width: 200,
    fixed: 'right'
  }
]

const petsData = ref([])
const pagination = reactive({
  current: 1,
  pageSize: 10,
  total: 0,
  showSizeChanger: true,
  showTotal: (total) => `共 ${total} 条数据`
})

const loading = ref(false)
const detailModalVisible = ref(false)
const reviewModalVisible = ref(false)
const reviewLoading = ref(false)
const selectedPet = ref(null)
const reviewPet = ref(null)

const filterStatus = ref('')
const filterCategory = ref('')
const searchKeyword = ref('')

const reviewForm = reactive({
  status: 'approved',
  reviewMessage: ''
})

// 工具方法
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

const getStatusColor = (status) => {
  const colorMap = {
    pending: 'orange',
    approved: 'green',
    rejected: 'red'
  }
  return colorMap[status] || 'default'
}

// 数据加载
const loadPets = async () => {
  try {
    loading.value = true
    const res = await listPetVOByPageAdminUsingPost({
      current: pagination.current,
      pageSize: pagination.pageSize,
      status: filterStatus.value || undefined,
      searchText: searchKeyword.value || undefined
    })
    
    if (res.data.code === 0) {
      petsData.value = res.data.data.records || []
      pagination.total = res.data.data.total || 0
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

// 事件处理
const handleTableChange = (pag) => {
  pagination.current = pag.current
  pagination.pageSize = pag.pageSize
  loadPets()
}

const handleFilterChange = () => {
  pagination.current = 1
  loadPets()
}

const handleSearch = () => {
  pagination.current = 1
  loadPets()
}

const showDetailModal = (record) => {
  selectedPet.value = record
  detailModalVisible.value = true
}

const showReviewModal = (record) => {
  reviewPet.value = record
  reviewForm.status = 'approved'
  reviewForm.reviewMessage = ''
  reviewModalVisible.value = true
}

const handleReview = async () => {
  try {
    reviewLoading.value = true
    const res = await reviewPetUsingPost({
      id: reviewPet.value.id,
      status: reviewForm.status,
      reviewMessage: reviewForm.reviewMessage
    })
    
    if (res.data.code === 0) {
      message.success('审核成功')
      reviewModalVisible.value = false
      await loadPets()
    } else {
      message.error(res.data.message || '审核失败')
    }
  } catch (error) {
    message.error('审核失败')
    console.error(error)
  } finally {
    reviewLoading.value = false
  }
}

const handleDelete = async (id) => {
  try {
    loading.value = true
    const res = await deletePetAdminUsingPost({ id })
    
    if (res.data.code === 0) {
      message.success('删除成功')
      await loadPets()
    } else {
      message.error(res.data.message || '删除失败')
    }
  } catch (error) {
    message.error('删除失败')
    console.error(error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadPets()
})
</script>

<style scoped>
.pets-management {
  padding: 0;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.page-header h2 {
  margin: 0;
}

.pet-avatar {
  width: 60px;
  height: 60px;
  object-fit: cover;
  border-radius: 4px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
}

.user-name {
  font-size: 12px;
  color: #666;
}

.pet-detail {
  padding: 16px 0;
}

.pet-photos {
  width: 100%;
}

.detail-photo {
  width: 100%;
  height: 300px;
  object-fit: cover;
  border-radius: 8px;
}

.detail-content h3 {
  margin: 24px 0 12px 0;
  color: #333;
}

.detail-content p {
  color: #666;
  line-height: 1.6;
}

.review-pet-info {
  display: flex;
  gap: 16px;
  align-items: flex-start;
}

.review-pet-avatar {
  width: 80px;
  height: 80px;
  object-fit: cover;
  border-radius: 8px;
  flex-shrink: 0;
}

.review-pet-details {
  flex: 1;
}

.review-pet-details h3 {
  margin: 0 0 8px 0;
  color: #333;
}

.review-pet-details p {
  margin: 0;
  color: #666;
  line-height: 1.5;
}
</style>