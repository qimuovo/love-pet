<template>
  <div class="health-page">
    <div class="container">
      <div class="page-header">
        <h1>🏥 健康护理</h1>
        <p>专业的宠物健康护理知识，让您的爱宠健康成长</p>
      </div>

      <!-- 分类导航 -->
      <a-card class="category-nav">
        <a-tabs v-model:activeKey="activeCategory" @change="handleCategoryChange">
          <a-tab-pane key="all" tab="全部文章" />
          <a-tab-pane key="prevention" tab="🛡️ 疾病预防" />
          <a-tab-pane key="treatment" tab="💊 治疗护理" />
          <a-tab-pane key="emergency" tab="🚨 急救知识" />
          <a-tab-pane key="checkup" tab="🔍 健康检查" />
        </a-tabs>
      </a-card>

      <!-- 文章列表 -->
      <div class="articles-section">
        <a-row :gutter="[24, 24]">
          <a-col :span="16">
            <div class="articles-list">
              <a-card
                  v-for="article in filteredArticles"
                  :key="article.id"
                  hoverable
                  class="article-card"
                  @click="showArticleDetail(article)"
              >
                <a-row :gutter="16">
                  <a-col :span="6">
                    <img :src="article.image" :alt="article.title" class="article-image" />
                  </a-col>
                  <a-col :span="18">
                    <div class="article-content">
                      <div class="article-header">
                        <h3>{{ article.title }}</h3>
                        <a-tag :color="getCategoryColor(article.category)">
                          {{ getCategoryName(article.category) }}
                        </a-tag>
                      </div>
                      <p class="article-summary">{{ article.summary }}</p>
                      <div class="article-meta">
                        <span>👁️ {{ article.views }} 阅读</span>
                        <span>❤️ {{ article.likes }} 点赞</span>
                        <span>📅 {{ article.publishDate }}</span>
                        <span>⏱️ {{ article.readTime }} 分钟阅读</span>
                      </div>
                    </div>
                  </a-col>
                </a-row>
              </a-card>
            </div>
          </a-col>

          <a-col :span="8">
            <!-- 热门文章 -->
            <a-card title="🔥 热门文章" class="sidebar-card">
              <div class="hot-articles">
                <div
                    v-for="(article, index) in hotArticles"
                    :key="article.id"
                    class="hot-article-item"
                    @click="showArticleDetail(article)"
                >
                  <div class="hot-rank">{{ index + 1 }}</div>
                  <div class="hot-content">
                    <h4>{{ article.title }}</h4>
                    <span class="hot-views">{{ article.views }} 阅读</span>
                  </div>
                </div>
              </div>
            </a-card>

            <!-- 健康小贴士 -->
            <a-card title="💡 健康小贴士" class="sidebar-card">
              <div class="health-tips">
                <a-alert
                    v-for="tip in healthTips"
                    :key="tip.id"
                    :message="tip.title"
                    :description="tip.content"
                    :type="tip.type"
                    show-icon
                    style="margin-bottom: 12px;"
                />
              </div>
            </a-card>
          </a-col>
        </a-row>
      </div>

      <!-- 文章详情模态框 -->
      <a-modal
          v-model:open="detailModalVisible"
          :title="selectedArticle?.title"
          width="900px"
          :footer="null"
      >
        <div v-if="selectedArticle" class="article-detail">
          <div class="article-detail-header">
            <img :src="selectedArticle.image" :alt="selectedArticle.title" class="detail-image" />
            <div class="detail-meta">
              <a-tag :color="getCategoryColor(selectedArticle.category)">
                {{ getCategoryName(selectedArticle.category) }}
              </a-tag>
              <span>发布时间: {{ selectedArticle.publishDate }}</span>
              <span>阅读时间: {{ selectedArticle.readTime }} 分钟</span>
            </div>
          </div>

          <div class="article-detail-content">
            <div v-html="selectedArticle.content"></div>
          </div>

          <div class="article-actions">
            <a-button type="primary" @click="likeArticle(selectedArticle)">
              ❤️ 点赞 ({{ selectedArticle.likes }})
            </a-button>
            <a-button @click="shareArticle(selectedArticle)">
              📤 分享
            </a-button>
          </div>
        </div>
      </a-modal>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const activeCategory = ref('all')
const detailModalVisible = ref(false)
const selectedArticle = ref(null)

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

const hotArticles = ref([
  { id: 1, title: '猫咪疫苗接种完全指南', views: 2580 },
  { id: 2, title: '狗狗常见皮肤病的识别与治疗', views: 1890 }
])

const healthTips = ref([
  {
    id: 1,
    type: 'info',
    title: '定期驱虫',
    content: '建议每3个月给宠物进行一次体内外驱虫，预防寄生虫感染。'
  },
  {
    id: 2,
    type: 'warning',
    title: '注意饮食',
    content: '巧克力、洋葱、葡萄等食物对宠物有毒，千万不要喂食。'
  }
])

const filteredArticles = computed(() => {
  if (activeCategory.value === 'all') {
    return articlesData.value
  }
  return articlesData.value.filter(article => article.category === activeCategory.value)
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

const handleCategoryChange = (key) => {
  activeCategory.value = key
}

const showArticleDetail = (article) => {
  selectedArticle.value = article
  detailModalVisible.value = true
}

const likeArticle = (article) => {
  article.likes++
}

const shareArticle = (article) => {
  console.log('分享文章:', article.title)
}
</script>

<style scoped>
.health-page {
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

.category-nav {
  margin-bottom: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.articles-section {
  margin-bottom: 32px;
}

.articles-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.article-card {
  border-radius: 8px;
  transition: all 0.3s;
  cursor: pointer;
}

.article-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.15);
}

.article-image {
  width: 100%;
  height: 120px;
  object-fit: cover;
  border-radius: 6px;
}

.article-content {
  height: 100%;
  display: flex;
  flex-direction: column;
}

.article-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 8px;
}

.article-header h3 {
  margin: 0;
  font-size: 18px;
  color: #333;
  flex: 1;
  margin-right: 12px;
}

.article-summary {
  color: #666;
  line-height: 1.6;
  margin-bottom: 12px;
  flex: 1;
}

.article-meta {
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: #999;
}

.sidebar-card {
  margin-bottom: 16px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.hot-articles {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.hot-article-item {
  display: flex;
  align-items: center;
  padding: 8px;
  border-radius: 6px;
  cursor: pointer;
  transition: background 0.3s;
}

.hot-article-item:hover {
  background: #f5f5f5;
}

.hot-rank {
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
  margin-right: 12px;
}

.hot-content {
  flex: 1;
}

.hot-content h4 {
  margin: 0 0 4px 0;
  font-size: 14px;
  color: #333;
}

.hot-views {
  font-size: 12px;
  color: #999;
}

.health-tips {
  display: flex;
  flex-direction: column;
}

.article-detail {
  padding: 16px 0;
}

.article-detail-header {
  margin-bottom: 24px;
}

.detail-image {
  width: 100%;
  max-height: 300px;
  object-fit: cover;
  border-radius: 8px;
  margin-bottom: 16px;
}

.detail-meta {
  display: flex;
  gap: 16px;
  align-items: center;
  font-size: 14px;
  color: #666;
}

.article-detail-content {
  line-height: 1.8;
  color: #333;
}

.article-detail-content :deep(h3) {
  color: #333;
  margin: 24px 0 12px 0;
}

.article-detail-content :deep(p) {
  margin-bottom: 16px;
}

.article-detail-content :deep(ul),
.article-detail-content :deep(ol) {
  margin-bottom: 16px;
  padding-left: 24px;
}

.article-detail-content :deep(li) {
  margin-bottom: 8px;
}

.article-actions {
  margin-top: 24px;
  padding-top: 24px;
  border-top: 1px solid #f0f0f0;
  display: flex;
  gap: 12px;
}
</style>
