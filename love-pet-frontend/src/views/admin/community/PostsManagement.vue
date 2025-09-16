<template>
  <div class="posts-management">
    <div class="page-header">
      <h2>帖子管理</h2>
      <div class="header-actions">
        <a-space>
          <a-select
            v-model:value="filterCategory"
            placeholder="分类"
            style="width: 120px"
            @change="handleFilterChange"
          >
            <a-select-option value="">全部分类</a-select-option>
            <a-select-option value="experience">养宠经验</a-select-option>
            <a-select-option value="question">求助问答</a-select-option>
            <a-select-option value="show">萌宠展示</a-select-option>
            <a-select-option value="health">健康咨询</a-select-option>
            <a-select-option value="training">训练交流</a-select-option>
          </a-select>
          <a-select
            v-model:value="filterStatus"
            placeholder="状态"
            style="width: 120px"
            @change="handleFilterChange"
          >
            <a-select-option value="">全部状态</a-select-option>
            <a-select-option value="published">已发布</a-select-option>
            <a-select-option value="pending">待审核</a-select-option>
            <a-select-option value="rejected">已拒绝</a-select-option>
          </a-select>
          <a-input-search
            v-model:value="searchKeyword"
            placeholder="搜索标题/作者"
            style="width: 200px"
            @search="handleSearch"
          />
        </a-space>
      </div>
    </div>

    <a-table
      :columns="columns"
      :data-source="filteredPosts"
      :pagination="pagination"
      :loading="loading"
      @change="handleTableChange"
      rowKey="id"
    >
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'category'">
          <a-tag :color="getCategoryColor(record.category)">
            {{ getCategoryName(record.category) }}
          </a-tag>
        </template>
        <template v-if="column.key === 'status'">
          <a-tag :color="getStatusColor(record.status)">
            {{ getStatusName(record.status) }}
          </a-tag>
        </template>
        <template v-if="column.key === 'action'">
          <a-space>
            <a-button type="primary" size="small" @click="showDetailModal(record)">
              <EyeOutlined /> 详情
            </a-button>
            <a-dropdown v-if="record.status === 'pending'">
              <a-button type="primary" size="small">
                <CheckOutlined /> 审核
                <DownOutlined />
              </a-button>
              <template #overlay>
                <a-menu @click="({ key }) => handleAudit(record.id, key)">
                  <a-menu-item key="published">通过</a-menu-item>
                  <a-menu-item key="rejected">拒绝</a-menu-item>
                </a-menu>
              </template>
            </a-dropdown>
            <a-popconfirm
              title="确定要删除这个帖子吗？"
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

    <!-- 帖子详情模态框 -->
    <a-modal
      title="帖子详情"
      :visible="detailModalVisible"
      @cancel="detailModalVisible = false"
      :footer="null"
      width="800px"
    >
      <div v-if="selectedPost" class="post-detail">
        <h2>{{ selectedPost.title }}</h2>
        <div class="post-meta">
          <a-tag :color="getCategoryColor(selectedPost.category)">
            {{ getCategoryName(selectedPost.category) }}
          </a-tag>
          <a-tag :color="getStatusColor(selectedPost.status)">
            {{ getStatusName(selectedPost.status) }}
          </a-tag>
          <span>作者: {{ selectedPost.author }}</span>
          <span>发布时间: {{ selectedPost.publishTime }}</span>
          <span>浏览量: {{ selectedPost.views }}</span>
          <span>点赞数: {{ selectedPost.likes }}</span>
          <span>评论数: {{ selectedPost.comments }}</span>
        </div>
        
        <div class="post-content">
          <div v-html="selectedPost.content"></div>
        </div>
        
        <div v-if="selectedPost.images && selectedPost.images.length > 0" class="post-images">
          <h3>附图</h3>
          <div class="image-grid">
            <div v-for="(image, index) in selectedPost.images" :key="index" class="image-item">
              <img :src="image" :alt="`图片${index + 1}`" />
            </div>
          </div>
        </div>
        
        <div class="post-comments" v-if="selectedPost.commentList && selectedPost.commentList.length > 0">
          <h3>评论 ({{ selectedPost.commentList.length }})</h3>
          <a-list
            :data-source="selectedPost.commentList"
            :pagination="false"
            size="small"
          >
            <template #renderItem="{ item }">
              <a-list-item>
                <a-list-item-meta>
                  <template #avatar>
                    <a-avatar :src="item.avatar">{{ item.username.charAt(0) }}</a-avatar>
                  </template>
                  <template #title>{{ item.username }}</template>
                  <template #description>
                    <div>{{ item.content }}</div>
                    <div class="comment-time">{{ item.time }}</div>
                  </template>
                </a-list-item-meta>
              </a-list-item>
            </template>
          </a-list>
        </div>
      </div>
    </a-modal>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { message } from 'ant-design-vue'
import { 
  EyeOutlined, 
  DeleteOutlined, 
  CheckOutlined, 
  DownOutlined 
} from '@ant-design/icons-vue'

const columns = [
  {
    title: 'ID',
    dataIndex: 'id',
    key: 'id',
    width: 60
  },
  {
    title: '标题',
    dataIndex: 'title',
    key: 'title'
  },
  {
    title: '作者',
    dataIndex: 'author',
    key: 'author',
    width: 120
  },
  {
    title: '分类',
    dataIndex: 'category',
    key: 'category',
    width: 120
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
    width: 100
  },
  {
    title: '点赞数',
    dataIndex: 'likes',
    key: 'likes',
    width: 100
  },
  {
    title: '评论数',
    dataIndex: 'comments',
    key: 'comments',
    width: 100
  },
  {
    title: '发布时间',
    dataIndex: 'publishTime',
    key: 'publishTime',
    width: 150
  },
  {
    title: '操作',
    key: 'action',
    width: 220,
    fixed: 'right'
  }
]

const postsData = ref([
  {
    id: 1,
    title: '新手养猫需要准备什么？',
    author: '猫咪爱好者',
    category: 'experience',
    status: 'published',
    views: 1256,
    likes: 89,
    comments: 15,
    publishTime: '2024-01-15 14:30',
    content: `
      <p>作为一个新手养猫，我想分享一下我的经验。首先需要准备的物品包括：</p>
      <ul>
        <li>猫粮和猫粮盆</li>
        <li>猫砂和猫砂盆</li>
        <li>猫窝</li>
        <li>猫抓板</li>
        <li>猫玩具</li>
      </ul>
      <p>此外，还需要提前了解猫咪的习性和基本护理知识，确保能够给猫咪提供良好的生活环境。</p>
    `,
    images: [
      'https://img.keaitupian.cn/uploads/upimg/1597372353577123.jpg',
      'https://safe-img.xhscdn.com/bw1/b7e70078-a5c7-4a4b-8ce4-e30071e78639?imageView2/2/w/1080/format/jpg'
    ],
    commentList: [
      {
        id: 1,
        username: '资深猫奴',
        avatar: 'http://47.113.117.43:9000/three-going/20250413/0da45946-11d8-4c0e-b31f-9ed64b7b43a0-OIP.jpg',
        content: '建议再准备一个猫爬架，猫咪很喜欢爬高的地方。',
        time: '2024-01-15 15:20'
      },
      {
        id: 2,
        username: '新手铲屎官',
        avatar: 'http://47.113.117.43:9000/three-going/20250413/f3cb491d-9c43-4a09-a38e-0283d4a1ab5f-pic03.jpg',
        content: '感谢分享，对我很有帮助！',
        time: '2024-01-15 16:05'
      }
    ]
  },
  {
    id: 2,
    title: '我家狗狗最近不爱吃饭怎么办？',
    author: '狗狗训练师',
    category: 'question',
    status: 'pending',
    views: 0,
    likes: 0,
    comments: 0,
    publishTime: '2024-01-16 09:15',
    content: `
      <p>我家金毛最近几天食欲不振，不怎么吃饭，但精神状态还可以，会正常玩耍。</p>
      <p>我尝试过换不同的狗粮，也试过添加一些肉类，但效果不明显。</p>
      <p>请问这种情况应该怎么处理？是否需要带去医院检查？</p>
    `,
    images: [
      'https://qimuovo-picgo.oss-cn-guangzhou.aliyuncs.com/note/taidi.jpg'
    ],
    commentList: []
  },
  {
    id: 3,
    title: '分享一下我家猫咪的照片',
    author: '猫咪美食家',
    category: 'show',
    status: 'published',
    views: 2580,
    likes: 156,
    comments: 23,
    publishTime: '2024-01-14 18:45',
    content: `
      <p>这是我家的布偶猫，名叫奶油，今年2岁了。</p>
      <p>它非常喜欢玩逗猫棒，每天都要玩好几次。</p>
      <p>分享一些它的日常照片，希望大家喜欢！</p>
    `,
    images: [
      'https://pic4.zhimg.com/v2-ec49a422d44005eadeab85124bc409a7_r.jpg?source=1940ef5c',
      'https://pic2.zhimg.com/v2-db5864a83160f1700fee6d4da08eb32d_r.jpg?source=1940ef5c',
      'https://qimuovo-picgo.oss-cn-guangzhou.aliyuncs.com/note/samoye.jpg'
    ],
    commentList: [
      {
        id: 1,
        username: '猫咪爱好者',
        avatar: 'http://47.113.117.43:9000/three-going/20250413/f3cb491d-9c43-4a09-a38e-0283d4a1ab5f-pic03.jpg',
        content: '好可爱的猫咪！毛色真漂亮。',
        time: '2024-01-14 19:10'
      },
      {
        id: 2,
        username: '布偶控',
        avatar: 'http://47.113.117.43:9000/three-going/20250413/0da45946-11d8-4c0e-b31f-9ed64b7b43a0-OIP.jpg',
        content: '布偶猫真的太美了，我也想养一只。',
        time: '2024-01-14 20:25'
      }
    ]
  },
  {
    id: 4,
    title: '广告推销帖',
    author: '推销员',
    category: 'experience',
    status: 'rejected',
    views: 0,
    likes: 0,
    comments: 0,
    publishTime: '2024-01-16 10:30',
    content: `
      <p>推销各种宠物用品，价格优惠，联系方式：...</p>
    `,
    images: [],
    commentList: []
  }
])

const pagination = reactive({
  current: 1,
  pageSize: 10,
  total: 4,
  showSizeChanger: true,
  showTotal: (total) => `共 ${total} 条数据`
})

const loading = ref(false)
const detailModalVisible = ref(false)
const selectedPost = ref(null)

const filterCategory = ref('')
const filterStatus = ref('')
const searchKeyword = ref('')

const filteredPosts = computed(() => {
  let filtered = postsData.value

  if (filterCategory.value) {
    filtered = filtered.filter(post => post.category === filterCategory.value)
  }

  if (filterStatus.value) {
    filtered = filtered.filter(post => post.status === filterStatus.value)
  }

  if (searchKeyword.value) {
    const keyword = searchKeyword.value.toLowerCase()
    filtered = filtered.filter(post => 
      post.title.toLowerCase().includes(keyword) || 
      post.author.toLowerCase().includes(keyword)
    )
  }

  return filtered
})

const getCategoryName = (category) => {
  const categoryMap = {
    experience: '养宠经验',
    question: '求助问答',
    show: '萌宠展示',
    health: '健康咨询',
    training: '训练交流'
  }
  return categoryMap[category] || '其他'
}

const getCategoryColor = (category) => {
  const colorMap = {
    experience: 'blue',
    question: 'orange',
    show: 'purple',
    health: 'green',
    training: 'cyan'
  }
  return colorMap[category] || 'default'
}

const getStatusName = (status) => {
  const statusMap = {
    published: '已发布',
    pending: '待审核',
    rejected: '已拒绝'
  }
  return statusMap[status] || '未知'
}

const getStatusColor = (status) => {
  const colorMap = {
    published: 'green',
    pending: 'orange',
    rejected: 'red'
  }
  return colorMap[status] || 'default'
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

const showDetailModal = (record) => {
  selectedPost.value = record
  detailModalVisible.value = true
}

const handleAudit = async (id, status) => {
  try {
    loading.value = true
    
    // 模拟API请求
    await new Promise(resolve => setTimeout(resolve, 1000))
    
    // 更新帖子状态
    const index = postsData.value.findIndex(post => post.id === id)
    if (index !== -1) {
      postsData.value[index].status = status
      message.success(`帖子已${status === 'published' ? '通过审核' : '拒绝'}`)
    }
  } catch (error) {
    message.error('操作失败，请重试')
  } finally {
    loading.value = false
  }
}

const handleDelete = async (id) => {
  try {
    loading.value = true
    
    // 模拟API请求
    await new Promise(resolve => setTimeout(resolve, 1000))
    
    postsData.value = postsData.value.filter(post => post.id !== id)
    pagination.total -= 1
    
    message.success('帖子删除成功')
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
.posts-management {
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

.post-meta {
  display: flex;
  gap: 16px;
  align-items: center;
  margin-bottom: 24px;
  flex-wrap: wrap;
  font-size: 14px;
  color: #666;
}

.post-content {
  margin-bottom: 24px;
  border: 1px solid #f0f0f0;
  padding: 16px;
  border-radius: 4px;
  background: #fafafa;
}

.post-content :deep(p) {
  margin-bottom: 16px;
}

.post-content :deep(ul) {
  margin-bottom: 16px;
  padding-left: 24px;
}

.post-content :deep(li) {
  margin-bottom: 8px;
}

.post-images h3,
.post-comments h3 {
  margin: 24px 0 16px 0;
  color: #333;
}

.image-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(150px, 1fr));
  gap: 16px;
}

.image-item img {
  width: 100%;
  height: 150px;
  object-fit: cover;
  border-radius: 4px;
}

.comment-time {
  font-size: 12px;
  color: #999;
  margin-top: 4px;
}
</style>
