<template>
  <div class="articles-management">
    <div class="page-header">
      <h2>健康文章管理</h2>
      <div class="header-actions">
        <a-space>
          <a-select
            v-model:value="filterCategory"
            placeholder="分类"
            style="width: 120px"
            @change="handleFilterChange"
          >
            <a-select-option value="">全部分类</a-select-option>
            <a-select-option value="prevention">疾病预防</a-select-option>
            <a-select-option value="treatment">治疗护理</a-select-option>
            <a-select-option value="emergency">急救知识</a-select-option>
            <a-select-option value="checkup">健康检查</a-select-option>
          </a-select>
          <a-input-search
            v-model:value="searchKeyword"
            placeholder="搜索文章标题"
            style="width: 200px"
            @search="handleSearch"
          />
          <a-button type="primary" @click="showAddModal">
            <PlusOutlined /> 添加文章
          </a-button>
        </a-space>
      </div>
    </div>

    <a-table
      :columns="columns"
      :data-source="filteredArticles"
      :pagination="pagination"
      :loading="loading"
      @change="handleTableChange"
      rowKey="id"
    >
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'image'">
          <img :src="record.image" :alt="record.title" class="article-image" />
        </template>
        <template v-if="column.key === 'category'">
          <a-tag :color="getCategoryColor(record.category)">
            {{ getCategoryName(record.category) }}
          </a-tag>
        </template>
        <template v-if="column.key === 'action'">
          <a-space>
            <a-button type="primary" size="small" @click="showEditModal(record)">
              <EditOutlined /> 编辑
            </a-button>
            <a-button type="primary" size="small" @click="showDetailModal(record)">
              <EyeOutlined /> 详情
            </a-button>
            <a-popconfirm
              title="确定要删除这篇文章吗？"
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
    </a-table>

    <!-- 添加/编辑文章模态框 -->
    <a-modal
      :title="isEdit ? '编辑文章' : '添加文章'"
      :visible="modalVisible"
      @ok="handleModalOk"
      @cancel="handleModalCancel"
      :confirmLoading="modalLoading"
      width="800px"
    >
      <a-form
        :model="formData"
        :rules="rules"
        ref="formRef"
        layout="vertical"
      >
        <a-row :gutter="16">
          <a-col :span="16">
            <a-form-item label="文章标题" name="title">
              <a-input v-model:value="formData.title" placeholder="请输入文章标题" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item label="分类" name="category">
              <a-select v-model:value="formData.category" placeholder="请选择分类">
                <a-select-option value="prevention">疾病预防</a-select-option>
                <a-select-option value="treatment">治疗护理</a-select-option>
                <a-select-option value="emergency">急救知识</a-select-option>
                <a-select-option value="checkup">健康检查</a-select-option>
              </a-select>
            </a-form-item>
          </a-col>
        </a-row>
        <a-row :gutter="16">
          <a-col :span="12">
            <a-form-item label="阅读时间(分钟)" name="readTime">
              <a-input-number v-model:value="formData.readTime" :min="1" :max="60" style="width: 100%" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="发布日期" name="publishDate">
              <a-date-picker v-model:value="formData.publishDate" style="width: 100%" />
            </a-form-item>
          </a-col>
        </a-row>
        <a-form-item label="图片链接" name="image">
          <a-input v-model:value="formData.image" placeholder="请输入图片链接" />
        </a-form-item>
        <a-form-item label="文章摘要" name="summary">
          <a-textarea v-model:value="formData.summary" placeholder="请输入文章摘要" :rows="3" />
        </a-form-item>
        <a-form-item label="文章内容" name="content">
          <a-textarea v-model:value="formData.content" placeholder="请输入文章内容（支持HTML）" :rows="8" />
        </a-form-item>
      </a-form>
    </a-modal>

    <!-- 文章详情模态框 -->
    <a-modal
      title="文章详情"
      :visible="detailModalVisible"
      @cancel="detailModalVisible = false"
      :footer="null"
      width="800px"
    >
      <div v-if="selectedArticle" class="article-detail">
        <img :src="selectedArticle.image" :alt="selectedArticle.title" class="detail-image" />
        <h2>{{ selectedArticle.title }}</h2>
        <div class="article-meta">
          <a-tag :color="getCategoryColor(selectedArticle.category)">
            {{ getCategoryName(selectedArticle.category) }}
          </a-tag>
          <span>发布时间: {{ selectedArticle.publishDate }}</span>
          <span>阅读时间: {{ selectedArticle.readTime }} 分钟</span>
          <span>浏览量: {{ selectedArticle.views }}</span>
          <span>点赞数: {{ selectedArticle.likes }}</span>
        </div>
        <div class="article-summary">
          <h3>摘要</h3>
          <p>{{ selectedArticle.summary }}</p>
        </div>
        <div class="article-content">
          <h3>内容</h3>
          <div v-html="selectedArticle.content"></div>
        </div>
      </div>
    </a-modal>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { message } from 'ant-design-vue'
import { PlusOutlined, EditOutlined, DeleteOutlined, EyeOutlined } from '@ant-design/icons-vue'
import dayjs from 'dayjs'

const columns = [
  {
    title: 'ID',
    dataIndex: 'id',
    key: 'id',
    width: 60
  },
  {
    title: '图片',
    dataIndex: 'image',
    key: 'image',
    width: 100
  },
  {
    title: '标题',
    dataIndex: 'title',
    key: 'title'
  },
  {
    title: '分类',
    dataIndex: 'category',
    key: 'category',
    width: 120
  },
  {
    title: '阅读时间',
    dataIndex: 'readTime',
    key: 'readTime',
    width: 100,
    render: (text) => `${text}分钟`
  },
  {
    title: '浏览量',
    dataIndex: 'views',
    key: 'views',
    width: 100
  },
  {
    title: '点赞数',
    dataIndex: 'likes',
    key: 'likes',
    width: 100
  },
  {
    title: '发布日期',
    dataIndex: 'publishDate',
    key: 'publishDate',
    width: 120
  },
  {
    title: '操作',
    key: 'action',
    width: 220,
    fixed: 'right'
  }
]

const articlesData = ref([
  {
    id: 1,
    title: '猫咪疫苗接种完全指南',
    category: 'prevention',
    summary: '详细介绍猫咪各阶段需要接种的疫苗类型、时间安排和注意事项，帮助新手主人做好疫苗规划。',
    image: 'https://th.bing.com/th/id/OIP.TDKw8-p1rSmRoFRmgF7NggHaEu?r=0&rs=1&pid=ImgDetMain',
    views: 2580,
    likes: 156,
    publishDate: '2024-01-15',
    readTime: 8,
    content: `
      <h3>猫咪疫苗接种的重要性</h3>
      <p>疫苗接种是预防猫咪感染严重疾病的最有效方法。通过接种疫苗，可以帮助猫咪建立免疫力，预防猫瘟、猫鼻支、猫杯状病毒等常见疾病。</p>
      
      <h3>疫苗接种时间表</h3>
      <ul>
        <li><strong>6-8周龄：</strong>首次接种三联疫苗</li>
        <li><strong>10-12周龄：</strong>第二次三联疫苗</li>
        <li><strong>14-16周龄：</strong>第三次三联疫苗 + 狂犬疫苗</li>
        <li><strong>成年后：</strong>每年加强免疫一次</li>
      </ul>
      
      <h3>注意事项</h3>
      <p>接种疫苗前要确保猫咪身体健康，接种后观察是否有不良反应。如出现食欲不振、精神萎靡等症状，应及时就医。</p>
    `
  },
  {
    id: 2,
    title: '狗狗常见皮肤病的识别与治疗',
    category: 'treatment',
    summary: '介绍狗狗常见的皮肤病症状、成因和治疗方法，包括湿疹、真菌感染、过敏性皮炎等。',
    image: 'https://pic3.zhimg.com/v2-05c0160dfe4d13bfa48576613d1727ae_r.jpg',
    views: 1890,
    likes: 98,
    publishDate: '2024-01-12',
    readTime: 6,
    content: `
      <h3>常见皮肤病类型</h3>
      <p>狗狗皮肤病主要包括细菌性皮炎、真菌感染、过敏性皮炎和寄生虫感染等。</p>
      
      <h3>症状识别</h3>
      <ul>
        <li>皮肤红肿、瘙痒</li>
        <li>毛发脱落</li>
        <li>皮屑增多</li>
        <li>异味</li>
      </ul>
      
      <h3>治疗建议</h3>
      <p>发现症状后应及时就医，根据医生诊断使用相应的药物治疗。同时要保持环境清洁，定期洗澡和梳毛。</p>
    `
  }
])

const pagination = reactive({
  current: 1,
  pageSize: 10,
  total: 2,
  showSizeChanger: true,
  showTotal: (total) => `共 ${total} 条数据`
})

const loading = ref(false)
const modalVisible = ref(false)
const detailModalVisible = ref(false)
const modalLoading = ref(false)
const isEdit = ref(false)
const formRef = ref(null)
const selectedArticle = ref(null)

const filterCategory = ref('')
const searchKeyword = ref('')

const formData = reactive({
  id: null,
  title: '',
  category: '',
  summary: '',
  image: '',
  readTime: 5,
  publishDate: null,
  content: ''
})

const rules = {
  title: [{ required: true, message: '请输入文章标题', trigger: 'blur' }],
  category: [{ required: true, message: '请选择分类', trigger: 'change' }],
  summary: [{ required: true, message: '请输入文章摘要', trigger: 'blur' }],
  image: [{ required: true, message: '请输入图片链接', trigger: 'blur' }],
  readTime: [{ required: true, message: '请输入阅读时间', trigger: 'blur' }],
  publishDate: [{ required: true, message: '请选择发布日期', trigger: 'change' }],
  content: [{ required: true, message: '请输入文章内容', trigger: 'blur' }]
}

const filteredArticles = computed(() => {
  let filtered = articlesData.value

  if (filterCategory.value) {
    filtered = filtered.filter(article => article.category === filterCategory.value)
  }

  if (searchKeyword.value) {
    filtered = filtered.filter(article => 
      article.title.toLowerCase().includes(searchKeyword.value.toLowerCase())
    )
  }

  return filtered
})

const getCategoryName = (category) => {
  const categoryMap = {
    prevention: '疾病预防',
    treatment: '治疗护理',
    emergency: '急救知识',
    checkup: '健康检查'
  }
  return categoryMap[category] || '其他'
}

const getCategoryColor = (category) => {
  const colorMap = {
    prevention: 'green',
    treatment: 'blue',
    emergency: 'red',
    checkup: 'orange'
  }
  return colorMap[category] || 'default'
}

const handleTableChange = (pag) => {
  pagination.current = pag.current
  pagination.pageSize = pag.pageSize
}

const handleFilterChange = () => {
  // 筛选逻辑已在computed中处理
}

const handleSearch = () => {
  // 搜索逻辑已在computed中处理
}

const showAddModal = () => {
  isEdit.value = false
  resetFormData()
  modalVisible.value = true
}

const showEditModal = (record) => {
  isEdit.value = true
  formData.id = record.id
  formData.title = record.title
  formData.category = record.category
  formData.summary = record.summary
  formData.image = record.image
  formData.readTime = record.readTime
  formData.publishDate = dayjs(record.publishDate)
  formData.content = record.content
  modalVisible.value = true
}

const showDetailModal = (record) => {
  selectedArticle.value = record
  detailModalVisible.value = true
}

const resetFormData = () => {
  formData.id = null
  formData.title = ''
  formData.category = ''
  formData.summary = ''
  formData.image = ''
  formData.readTime = 5
  formData.publishDate = null
  formData.content = ''
}

const handleModalOk = async () => {
  try {
    modalLoading.value = true
    
    // 模拟API请求
    await new Promise(resolve => setTimeout(resolve, 1000))
    
    const articleData = {
      ...formData,
      publishDate: formData.publishDate.format('YYYY-MM-DD'),
      views: isEdit.value ? undefined : 0,
      likes: isEdit.value ? undefined : 0
    }
    
    if (isEdit.value) {
      // 编辑现有文章
      const index = articlesData.value.findIndex(item => item.id === formData.id)
      if (index !== -1) {
        articlesData.value[index] = {
          ...articlesData.value[index],
          ...articleData
        }
      }
      message.success('文章更新成功')
    } else {
      // 添加新文章
      const newId = articlesData.value.length > 0 
        ? Math.max(...articlesData.value.map(item => item.id)) + 1 
        : 1
      articlesData.value.push({
        ...articleData,
        id: newId,
        views: 0,
        likes: 0
      })
      pagination.total += 1
      message.success('文章添加成功')
    }
    
    modalVisible.value = false
  } catch (error) {
    message.error('操作失败，请重试')
  } finally {
    modalLoading.value = false
  }
}

const handleModalCancel = () => {
  modalVisible.value = false
}

const handleDelete = async (id) => {
  try {
    loading.value = true
    
    // 模拟API请求
    await new Promise(resolve => setTimeout(resolve, 1000))
    
    articlesData.value = articlesData.value.filter(item => item.id !== id)
    pagination.total -= 1
    
    message.success('文章删除成功')
  } catch (error) {
    message.error('删除失败，请重试')
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  // 在实际应用中，这里应该调用API获取数据
})
</script>

<style scoped>
.articles-management {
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

.article-image {
  width: 60px;
  height: 60px;
  object-fit: cover;
  border-radius: 4px;
}

.detail-image {
  width: 100%;
  max-height: 300px;
  object-fit: cover;
  border-radius: 8px;
  margin-bottom: 16px;
}

.article-meta {
  display: flex;
  gap: 16px;
  align-items: center;
  margin-bottom: 16px;
  font-size: 14px;
  color: #666;
}

.article-summary,
.article-content {
  margin-bottom: 24px;
}

.article-summary h3,
.article-content h3 {
  color: #333;
  margin-bottom: 12px;
}

.article-content :deep(h3) {
  color: #333;
  margin: 24px 0 12px 0;
}

.article-content :deep(p) {
  margin-bottom: 16px;
}

.article-content :deep(ul) {
  margin-bottom: 16px;
  padding-left: 24px;
}

.article-content :deep(li) {
  margin-bottom: 8px;
}
</style>
