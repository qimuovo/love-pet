<template>
  <div class="community-page">
    <div class="container">
      <div class="page-header">
        <h1>💬 帖子交流</h1>
        <p>与千万宠物爱好者分享养宠心得，交流经验</p>
      </div>

      <!-- 发布帖子区域 -->
      <a-card class="post-editor" title="📝 发布新帖子">
        <a-form layout="vertical">
          <a-row :gutter="16">
            <a-col :span="12">
              <a-form-item label="帖子标题">
                <a-input
                    v-model:value="newPost.title"
                    placeholder="请输入帖子标题..."
                    :maxlength="50"
                />
              </a-form-item>
            </a-col>
            <a-col :span="6">
              <a-form-item label="分类">
                <a-select v-model:value="newPost.category" placeholder="选择分类">
                  <a-select-option value="experience">养宠经验</a-select-option>
                  <a-select-option value="question">求助问答</a-select-option>
                  <a-select-option value="show">萌宠展示</a-select-option>
                  <a-select-option value="health">健康咨询</a-select-option>
                  <a-select-option value="training">训练交流</a-select-option>
                </a-select>
              </a-form-item>
            </a-col>
            <a-col :span="6">
              <a-form-item label="宠物类型">
                <a-select v-model:value="newPost.petType" placeholder="选择宠物类型">
                  <a-select-option value="cat">猫咪</a-select-option>
                  <a-select-option value="dog">狗狗</a-select-option>
                  <a-select-option value="other">其他</a-select-option>
                </a-select>
              </a-form-item>
            </a-col>
          </a-row>
          <a-form-item label="帖子内容">
            <a-textarea
                v-model:value="newPost.content"
                placeholder="分享您的养宠心得、经验或问题..."
                :rows="4"
                :maxlength="500"
            />
          </a-form-item>
          <a-form-item>
            <a-space>
              <a-button type="primary" @click="publishPost" :loading="publishing">
                发布帖子
              </a-button>
              <a-button @click="resetForm">重置</a-button>
            </a-space>
          </a-form-item>
        </a-form>
      </a-card>

      <a-row :gutter="24">
        <a-col :span="16">
          <!-- 帖子筛选 -->
          <a-card class="filter-card">
            <a-row :gutter="16" align="middle">
              <a-col :span="6">
                <a-select v-model:value="filterCategory" placeholder="选择分类" style="width: 100%">
                  <a-select-option value="">全部分类</a-select-option>
                  <a-select-option value="experience">养宠经验</a-select-option>
                  <a-select-option value="question">求助问答</a-select-option>
                  <a-select-option value="show">萌宠展示</a-select-option>
                  <a-select-option value="health">健康咨询</a-select-option>
                  <a-select-option value="training">训练交流</a-select-option>
                </a-select>
              </a-col>
              <a-col :span="6">
                <a-select v-model:value="filterPetType" placeholder="宠物类型" style="width: 100%">
                  <a-select-option value="">全部类型</a-select-option>
                  <a-select-option value="cat">猫咪</a-select-option>
                  <a-select-option value="dog">狗狗</a-select-option>
                  <a-select-option value="other">其他</a-select-option>
                </a-select>
              </a-col>
              <a-col :span="6">
                <a-select v-model:value="sortBy" placeholder="排序方式" style="width: 100%">
                  <a-select-option value="latest">最新发布</a-select-option>
                  <a-select-option value="hot">最热门</a-select-option>
                  <a-select-option value="likes">最多点赞</a-select-option>
                  <a-select-option value="comments">最多评论</a-select-option>
                </a-select>
              </a-col>
              <a-col :span="6">
                <a-input-search
                    v-model:value="searchKeyword"
                    placeholder="搜索帖子..."
                    @search="handleSearch"
                />
              </a-col>
            </a-row>
          </a-card>

          <!-- 帖子列表 -->
          <div class="posts-list">
            <a-card
                v-for="post in filteredPosts"
                :key="post.id"
                hoverable
                class="post-card"
            >
              <div class="post-header">
                <div class="author-info">
                  <a-avatar :src="post.author.avatar" :size="40" />
                  <div class="author-details">
                    <h4>{{ post.author.name }}</h4>
                    <span class="post-time">{{ post.publishTime }}</span>
                  </div>
                </div>
                <div class="post-category">
                  <a-tag :color="getCategoryColor(post.category)">
                    {{ getCategoryName(post.category) }}
                  </a-tag>
                  <a-tag v-if="post.petType" :color="post.petType === 'cat' ? 'orange' : 'blue'">
                    {{ post.petType === 'cat' ? '🐱' : '🐶' }}
                  </a-tag>
                </div>
              </div>

              <div class="post-content">
                <h3 class="post-title">{{ post.title }}</h3>
                <p class="post-text">{{ post.content }}</p>

                <div v-if="post.images && post.images.length > 0" class="post-images">
                  <img
                      v-for="(image, index) in post.images.slice(0, 3)"
                      :key="index"
                      :src="image"
                      :alt="`图片 ${index + 1}`"
                      class="post-image"
                      @click="previewImage(image)"
                  />
                  <div v-if="post.images.length > 3" class="more-images">
                    +{{ post.images.length - 3 }}
                  </div>
                </div>
              </div>

              <div class="post-actions">
                <a-space size="large">
                  <a-button
                      type="text"
                      @click="toggleLike(post)"
                  >
                    {{ post.isLiked ? '❤️' : '🤍' }} {{ post.likes }}
                  </a-button>
                  <a-button
                      type="text"
                      @click="showComments(post)"
                  >
                    💬 {{ post.comments.length }}
                  </a-button>
                  <a-button type="text" @click="sharePost(post)">
                    📤 分享
                  </a-button>
                </a-space>
              </div>

              <!-- 评论区域 -->
              <div v-if="post.showComments" class="comments-section">
                <a-divider />
                <div class="comment-input">
                  <a-input
                      v-model:value="post.newComment"
                      placeholder="写下您的评论..."
                      @press-enter="addComment(post)"
                  >
                    <template #suffix>
                      <a-button type="link" @click="addComment(post)">发送</a-button>
                    </template>
                  </a-input>
                </div>

                <div class="comments-list">
                  <div v-for="comment in post.comments" :key="comment.id" class="comment-item">
                    <a-avatar :src="comment.author.avatar" :size="32" />
                    <div class="comment-content">
                      <div class="comment-header">
                        <span class="comment-author">{{ comment.author.name }}</span>
                        <span class="comment-time">{{ comment.time }}</span>
                      </div>
                      <p class="comment-text">{{ comment.content }}</p>
                      <div class="comment-actions">
                        <a-button
                            type="text"
                            size="small"
                            @click="toggleCommentLike(comment)"
                        >
                          {{ comment.isLiked ? '❤️' : '🤍' }} {{ comment.likes }}
                        </a-button>
                        <a-button type="text" size="small" @click="replyComment(comment)">
                          回复
                        </a-button>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </a-card>
          </div>
        </a-col>

        <a-col :span="8">
          <!-- 热门话题 -->
          <a-card title="🔥 热门话题" class="sidebar-card">
            <div class="hot-topics">
              <a-tag
                  v-for="topic in hotTopics"
                  :key="topic"
                  color="orange"
                  class="topic-tag"
                  @click="searchTopic(topic)"
              >
                # {{ topic }}
              </a-tag>
            </div>
          </a-card>

          <!-- 活跃用户 -->
          <a-card title="👥 活跃用户" class="sidebar-card">
            <div class="active-users">
              <div
                  v-for="(user, index) in activeUsers"
                  :key="user.id"
                  class="user-item"
              >
                <div class="user-rank">{{ index + 1 }}</div>
                <a-avatar :src="user.avatar" :size="36" />
                <div class="user-info">
                  <h4>{{ user.name }}</h4>
                  <span>{{ user.posts }} 帖子 · {{ user.likes }} 获赞</span>
                </div>
              </div>
            </div>
          </a-card>

          <!-- 今日数据 -->
          <a-card title="📊 今日数据" class="sidebar-card">
            <div class="daily-stats">
              <div class="stat-item">
                <div class="stat-number">{{ dailyStats.newPosts }}</div>
                <div class="stat-label">新帖子</div>
              </div>
              <div class="stat-item">
                <div class="stat-number">{{ dailyStats.newComments }}</div>
                <div class="stat-label">新评论</div>
              </div>
              <div class="stat-item">
                <div class="stat-number">{{ dailyStats.activeUsers }}</div>
                <div class="stat-label">活跃用户</div>
              </div>
              <div class="stat-item">
                <div class="stat-number">{{ dailyStats.totalLikes }}</div>
                <div class="stat-label">总点赞</div>
              </div>
            </div>
          </a-card>
        </a-col>
      </a-row>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const publishing = ref(false)
const filterCategory = ref('')
const filterPetType = ref('')
const sortBy = ref('latest')
const searchKeyword = ref('')

const newPost = ref({
  title: '',
  category: '',
  petType: '',
  content: ''
})

const postsData = ref([
  {
    id: 1,
    title: '我家橘猫的减肥成功经验分享',
    category: 'experience',
    petType: 'cat',
    content: '我家橘猫小胖从8公斤成功减到6公斤，用了半年时间。主要是控制饮食和增加运动，现在分享一下具体的方法...',
    author: {
      id: 1,
      name: '猫奴小王',
      avatar: 'http://47.113.117.43:9000/my-pictures/avatar/avatar01.jpg'
    },
    publishTime: '2小时前',
    likes: 156,
    isLiked: false,
    images: [
      'https://img.keaitupian.cn/uploads/upimg/1597372353577123.jpg',
      'https://safe-img.xhscdn.com/bw1/b7e70078-a5c7-4a4b-8ce4-e30071e78639?imageView2/2/w/1080/format/jpg'
    ],
    comments: [
      {
        id: 1,
        author: {
          id: 2,
          name: '爱猫人士',
          avatar: 'http://47.113.117.43:9000/three-going/20250413/f3cb491d-9c43-4a09-a38e-0283d4a1ab5f-pic03.jpg'
        },
        content: '太棒了！我家猫咪也需要减肥，能详细说说饮食控制的方法吗？',
        time: '1小时前',
        likes: 12,
        isLiked: false
      }
    ],
    showComments: false,
    newComment: ''
  }
])

const hotTopics = ref([
  '猫咪减肥',
  '狗狗训练',
  '疫苗接种',
  '营养搭配',
  '行为纠正',
  '萌宠摄影'
])

const activeUsers = ref([
  {
    id: 1,
    name: '猫奴小王',
    avatar: 'http://47.113.117.43:9000/my-pictures/avatar/avatar01.jpg',
    posts: 45,
    likes: 1234
  }
])

const dailyStats = ref({
  newPosts: 28,
  newComments: 156,
  activeUsers: 89,
  totalLikes: 567
})

const filteredPosts = computed(() => {
  let filtered = postsData.value.filter(post => {
    const categoryMatch = !filterCategory.value || post.category === filterCategory.value
    const petTypeMatch = !filterPetType.value || post.petType === filterPetType.value
    const keywordMatch = !searchKeyword.value ||
        post.title.toLowerCase().includes(searchKeyword.value.toLowerCase()) ||
        post.content.toLowerCase().includes(searchKeyword.value.toLowerCase())

    return categoryMatch && petTypeMatch && keywordMatch
  })

  // 排序
  switch (sortBy.value) {
    case 'hot':
      filtered.sort((a, b) => (b.likes + b.comments.length * 2) - (a.likes + a.comments.length * 2))
      break
    case 'likes':
      filtered.sort((a, b) => b.likes - a.likes)
      break
    case 'comments':
      filtered.sort((a, b) => b.comments.length - a.comments.length)
      break
    default: // latest
      filtered.sort((a, b) => b.id - a.id)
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
    experience: 'green',
    question: 'orange',
    show: 'purple',
    health: 'red',
    training: 'blue'
  }
  return colorMap[category] || 'default'
}

const publishPost = () => {
  if (!newPost.value.title || !newPost.value.content || !newPost.value.category) {
    return
  }

  publishing.value = true

  // 模拟发布过程
  setTimeout(() => {
    const post = {
      id: Date.now(),
      title: newPost.value.title,
      category: newPost.value.category,
      petType: newPost.value.petType,
      content: newPost.value.content,
      author: {
        id: 999,
        name: '我',
        avatar: 'http://47.113.117.43:9000/three-going/20250413/0da45946-11d8-4c0e-b31f-9ed64b7b43a0-OIP.jpg'
      },
      publishTime: '刚刚',
      likes: 0,
      isLiked: false,
      images: [],
      comments: [],
      showComments: false,
      newComment: ''
    }

    postsData.value.unshift(post)
    resetForm()
    publishing.value = false
  }, 1000)
}

const resetForm = () => {
  newPost.value = {
    title: '',
    category: '',
    petType: '',
    content: ''
  }
}

const toggleLike = (post) => {
  post.isLiked = !post.isLiked
  post.likes += post.isLiked ? 1 : -1
}

const showComments = (post) => {
  post.showComments = !post.showComments
}

const addComment = (post) => {
  if (!post.newComment.trim()) return

  const comment = {
    id: Date.now(),
    author: {
      id: 999,
      name: '我',
      avatar: 'http://47.113.117.43:9000/three-going/20250413/0da45946-11d8-4c0e-b31f-9ed64b7b43a0-OIP.jpg'
    },
    content: post.newComment,
    time: '刚刚',
    likes: 0,
    isLiked: false
  }

  post.comments.push(comment)
  post.newComment = ''
}

const toggleCommentLike = (comment) => {
  comment.isLiked = !comment.isLiked
  comment.likes += comment.isLiked ? 1 : -1
}

const replyComment = (comment) => {
  console.log('回复评论:', comment)
}

const sharePost = (post) => {
  console.log('分享帖子:', post.title)
}

const previewImage = (image) => {
  console.log('预览图片:', image)
}

const searchTopic = (topic) => {
  searchKeyword.value = topic
}

const handleSearch = () => {
  // 搜索逻辑已在computed中处理
}
</script>

<style scoped>
.community-page {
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
  margin: 0;
}

.post-editor {
  margin-bottom: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.filter-card {
  margin-bottom: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.posts-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.post-card {
  border-radius: 8px;
  transition: all 0.3s;
}

.post-card:hover {
  box-shadow: 0 4px 12px rgba(0,0,0,0.15);
}

.post-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.author-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.author-details h4 {
  margin: 0;
  font-size: 16px;
  color: #333;
}

.post-time {
  font-size: 12px;
  color: #999;
}

.post-category {
  display: flex;
  gap: 8px;
}

.post-content {
  margin-bottom: 16px;
}

.post-title {
  margin: 0 0 8px 0;
  font-size: 18px;
  color: #333;
  line-height: 1.4;
}

.post-text {
  color: #666;
  line-height: 1.6;
  margin-bottom: 12px;
}

.post-images {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
  margin-bottom: 12px;
}

.post-image {
  width: 120px;
  height: 120px;
  object-fit: cover;
  border-radius: 6px;
  cursor: pointer;
  transition: transform 0.3s;
}

.post-image:hover {
  transform: scale(1.05);
}

.more-images {
  width: 120px;
  height: 120px;
  background: rgba(0,0,0,0.5);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 6px;
  font-size: 16px;
  font-weight: bold;
}

.post-actions {
  padding-top: 12px;
  border-top: 1px solid #f0f0f0;
}

.comments-section {
  margin-top: 16px;
}

.comment-input {
  margin-bottom: 16px;
}

.comments-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.comment-item {
  display: flex;
  gap: 12px;
}

.comment-content {
  flex: 1;
  background: #fafafa;
  padding: 12px;
  border-radius: 8px;
}

.comment-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 4px;
}

.comment-author {
  font-weight: bold;
  color: #333;
  font-size: 14px;
}

.comment-time {
  font-size: 12px;
  color: #999;
}

.comment-text {
  margin: 8px 0;
  color: #666;
  line-height: 1.5;
}

.comment-actions {
  display: flex;
  gap: 8px;
}

.sidebar-card {
  margin-bottom: 16px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.hot-topics {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.topic-tag {
  margin: 0;
  cursor: pointer;
  transition: all 0.3s;
}

.topic-tag:hover {
  transform: scale(1.05);
}

.active-users {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.user-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 8px;
  border-radius: 6px;
  transition: background 0.3s;
}

.user-item:hover {
  background: #f5f5f5;
}

.user-rank {
  width: 24px;
  height: 24px;
  background: #1890ff;
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-weight: bold;
}

.user-info {
  flex: 1;
}

.user-info h4 {
  margin: 0 0 4px 0;
  font-size: 14px;
  color: #333;
}

.user-info span {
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
</style>