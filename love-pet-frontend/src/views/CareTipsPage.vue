<template>
  <div class="care-tips-page">
    <div class="container">
      <div class="page-header">
        <h1>💡 养护技巧</h1>
        <p>实用的宠物日常护理小贴士，让您的爱宠更健康更美丽</p>
      </div>

      <!-- 分类筛选 -->
      <a-card class="filter-section">
        <a-row :gutter="16" align="middle">
          <a-col :span="6">
            <a-select v-model:value="selectedCategory" placeholder="选择分类" style="width: 100%">
              <a-select-option value="">全部分类</a-select-option>
              <a-select-option value="grooming">美容护理</a-select-option>
              <a-select-option value="health">健康护理</a-select-option>
              <a-select-option value="daily">日常护理</a-select-option>
              <a-select-option value="seasonal">季节护理</a-select-option>
            </a-select>
          </a-col>
          <a-col :span="6">
            <a-select v-model:value="selectedPetType" placeholder="宠物类型" style="width: 100%">
              <a-select-option value="">全部类型</a-select-option>
              <a-select-option value="cat">猫咪</a-select-option>
              <a-select-option value="dog">狗狗</a-select-option>
            </a-select>
          </a-col>
          <a-col :span="8">
            <a-input-search
                v-model:value="searchKeyword"
                placeholder="搜索护理技巧..."
                @search="handleSearch"
            />
          </a-col>
          <a-col :span="4">
            <a-button @click="resetFilters">重置筛选</a-button>
          </a-col>
        </a-row>
      </a-card>

      <a-row :gutter="24">
        <a-col :span="16">
          <!-- 护理技巧列表 -->
          <div class="tips-list">
            <a-card
                v-for="tip in filteredTips"
                :key="tip.id"
                hoverable
                class="tip-card"
                @click="showTipDetail(tip)"
            >
              <a-row :gutter="16">
                <a-col :span="8">
                  <div class="tip-image-container">
                    <img :src="tip.image" :alt="tip.title" class="tip-image" />
                    <div class="difficulty-badge">
                      <a-tag :color="getDifficultyColor(tip.difficulty)">
                        {{ tip.difficulty }}
                      </a-tag>
                    </div>
                  </div>
                </a-col>
                <a-col :span="16">
                  <div class="tip-content">
                    <div class="tip-header">
                      <h3>{{ tip.title }}</h3>
                      <div class="tip-meta">
                        <a-tag :color="getCategoryColor(tip.category)">
                          {{ getCategoryName(tip.category) }}
                        </a-tag>
                        <a-tag v-if="tip.petType" :color="tip.petType === 'cat' ? 'orange' : 'blue'">
                          {{ tip.petType === 'cat' ? '🐱 猫咪' : '🐶 狗狗' }}
                        </a-tag>
                      </div>
                    </div>
                    <p class="tip-summary">{{ tip.summary }}</p>
                    <div class="tip-stats">
                      <span>⏱️ {{ tip.duration }}</span>
                      <span>👍 {{ tip.likes }} 点赞</span>
                      <span>👀 {{ tip.views }} 浏览</span>
                      <span>⭐ {{ tip.rating }}/5</span>
                    </div>
                    <div class="tip-tools">
                      <span class="tools-label">所需工具:</span>
                      <a-tag v-for="tool in tip.tools.slice(0, 3)" :key="tool" size="small">
                        {{ tool }}
                      </a-tag>
                      <span v-if="tip.tools.length > 3" class="more-tools">+{{ tip.tools.length - 3 }}个</span>
                    </div>
                  </div>
                </a-col>
              </a-row>
            </a-card>
          </div>
        </a-col>

        <a-col :span="8">
          <!-- 热门技巧 -->
          <a-card title="🔥 热门技巧" class="sidebar-card">
            <div class="hot-tips">
              <div
                  v-for="(tip, index) in hotTips"
                  :key="tip.id"
                  class="hot-tip-item"
                  @click="showTipDetail(tip)"
              >
                <div class="hot-rank">{{ index + 1 }}</div>
                <div class="hot-content">
                  <h4>{{ tip.title }}</h4>
                  <div class="hot-stats">
                    <span>{{ tip.views }} 浏览</span>
                    <span>{{ tip.likes }} 点赞</span>
                  </div>
                </div>
              </div>
            </div>
          </a-card>
        </a-col>
      </a-row>

      <!-- 技巧详情模态框 -->
      <a-modal
          v-model:open="tipModalVisible"
          :title="selectedTip?.title"
          width="900px"
          :footer="null"
      >
        <div v-if="selectedTip" class="tip-detail">
          <div class="tip-detail-header">
            <img :src="selectedTip.image" :alt="selectedTip.title" class="detail-image" />
            <div class="detail-meta">
              <a-descriptions :column="2" bordered size="small">
                <a-descriptions-item label="分类">
                  <a-tag :color="getCategoryColor(selectedTip.category)">
                    {{ getCategoryName(selectedTip.category) }}
                  </a-tag>
                </a-descriptions-item>
                <a-descriptions-item label="难度">
                  <a-tag :color="getDifficultyColor(selectedTip.difficulty)">
                    {{ selectedTip.difficulty }}
                  </a-tag>
                </a-descriptions-item>
                <a-descriptions-item label="所需时间">{{ selectedTip.duration }}</a-descriptions-item>
                <a-descriptions-item label="适用对象">{{ selectedTip.suitableFor }}</a-descriptions-item>
              </a-descriptions>
            </div>
          </div>

          <div class="tip-detail-content">
            <h3>📝 技巧概述</h3>
            <p>{{ selectedTip.description }}</p>

            <h3>🛠️ 所需工具</h3>
            <div class="tools-list">
              <a-tag v-for="tool in selectedTip.tools" :key="tool" class="tool-tag">
                {{ tool }}
              </a-tag>
            </div>

            <h3>📋 操作步骤</h3>
            <a-steps direction="vertical" :current="selectedTip.steps.length">
              <a-step
                  v-for="(step, index) in selectedTip.steps"
                  :key="index"
                  :title="`步骤 ${index + 1}`"
                  :description="step.description"
              >
                <template #icon>
                  <div class="step-icon">{{ step.icon }}</div>
                </template>
              </a-step>
            </a-steps>

            <h3>⚠️ 注意事项</h3>
            <ul class="notes-list">
              <li v-for="note in selectedTip.notes" :key="note">{{ note }}</li>
            </ul>
          </div>

          <div class="tip-actions">
            <a-button type="primary" @click="likeTip(selectedTip)">
              👍 点赞 ({{ selectedTip.likes }})
            </a-button>
            <a-button @click="collectTip(selectedTip)">
              ⭐ 收藏
            </a-button>
            <a-button @click="shareTip(selectedTip)">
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

const selectedCategory = ref('')
const selectedPetType = ref('')
const searchKeyword = ref('')
const tipModalVisible = ref(false)
const selectedTip = ref(null)

const tipsData = ref([
  {
    id: 1,
    title: '如何为猫咪梳理毛发',
    category: 'grooming',
    petType: 'cat',
    difficulty: '简单',
    duration: '15-20分钟',
    summary: '正确的梳毛技巧可以减少掉毛，预防毛球症，增进与猫咪的感情',
    image: '/placeholder.svg?height=120&width=180',
    likes: 1234,
    views: 5678,
    rating: 4.8,
    tools: ['猫咪专用梳子', '除毛刷', '湿巾', '奖励零食'],
    suitableFor: '所有长毛和短毛猫咪',
    description: '定期梳毛是猫咪护理的重要环节，不仅能保持毛发健康，还能增进主人与猫咪的感情。正确的梳毛方法可以有效减少家中的猫毛，预防毛球症的发生。',
    steps: [
      {
        icon: '🧘',
        description: '让猫咪处于放松状态，可以在它心情好的时候进行'
      },
      {
        icon: '👋',
        description: '先用手轻抚猫咪，让它适应被触摸的感觉'
      },
      {
        icon: '🪮',
        description: '从头部开始，顺着毛发生长方向轻柔梳理'
      },
      {
        icon: '🔄',
        description: '逐渐移动到身体其他部位，注意避开敏感区域'
      },
      {
        icon: '🍖',
        description: '梳理过程中给予奖励和表扬，建立正面联想'
      }
    ],
    notes: [
      '动作要轻柔，避免拉扯毛发',
      '如果猫咪抗拒，不要强迫，可以分多次进行',
      '长毛猫建议每天梳理，短毛猫每周2-3次',
      '梳理时注意观察皮肤状况'
    ]
  }
])

const hotTips = ref([
  { id: 1, title: '如何为猫咪梳理毛发', views: 5678, likes: 1234 }
])

const filteredTips = computed(() => {
  return tipsData.value.filter(tip => {
    const categoryMatch = !selectedCategory.value || tip.category === selectedCategory.value
    const petTypeMatch = !selectedPetType.value || tip.petType === selectedPetType.value || tip.petType === ''
    const keywordMatch = !searchKeyword.value ||
        tip.title.toLowerCase().includes(searchKeyword.value.toLowerCase()) ||
        tip.summary.toLowerCase().includes(searchKeyword.value.toLowerCase())

    return categoryMatch && petTypeMatch && keywordMatch
  })
})

const getCategoryName = (category) => {
  const categoryMap = {
    grooming: '美容护理',
    health: '健康护理',
    daily: '日常护理',
    seasonal: '季节护理'
  }
  return categoryMap[category] || '其他'
}

const getCategoryColor = (category) => {
  const colorMap = {
    grooming: 'purple',
    health: 'green',
    daily: 'blue',
    seasonal: 'orange'
  }
  return colorMap[category] || 'default'
}

const getDifficultyColor = (difficulty) => {
  const colorMap = {
    '简单': 'green',
    '中等': 'orange',
    '困难': 'red'
  }
  return colorMap[difficulty] || 'default'
}

const handleSearch = () => {
  // 搜索逻辑已在computed中处理
}

const resetFilters = () => {
  selectedCategory.value = ''
  selectedPetType.value = ''
  searchKeyword.value = ''
}

const showTipDetail = (tip) => {
  selectedTip.value = tip
  tipModalVisible.value = true
}

const likeTip = (tip) => {
  tip.likes++
}

const collectTip = (tip) => {
  console.log('收藏技巧:', tip.title)
}

const shareTip = (tip) => {
  console.log('分享技巧:', tip.title)
}
</script>

<style scoped>
.care-tips-page {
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

.filter-section {
  margin-bottom: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.tips-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.tip-card {
  border-radius: 8px;
  transition: all 0.3s;
  cursor: pointer;
}

.tip-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.15);
}

.tip-image-container {
  position: relative;
}

.tip-image {
  width: 100%;
  height: 120px;
  object-fit: cover;
  border-radius: 6px;
}

.difficulty-badge {
  position: absolute;
  top: 8px;
  right: 8px;
}

.tip-content {
  height: 100%;
  display: flex;
  flex-direction: column;
}

.tip-header {
  margin-bottom: 8px;
}

.tip-header h3 {
  margin: 0 0 8px 0;
  font-size: 18px;
  color: #333;
}

.tip-meta {
  display: flex;
  gap: 8px;
  margin-bottom: 8px;
}

.tip-summary {
  color: #666;
  line-height: 1.6;
  margin-bottom: 12px;
  flex: 1;
}

.tip-stats {
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: #999;
  margin-bottom: 8px;
}

.tip-tools {
  display: flex;
  align-items: center;
  gap: 4px;
  flex-wrap: wrap;
}

.tools-label {
  font-size: 12px;
  color: #666;
  margin-right: 4px;
}

.more-tools {
  font-size: 12px;
  color: #999;
}

.sidebar-card {
  margin-bottom: 16px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.hot-tips {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.hot-tip-item {
  display: flex;
  align-items: center;
  padding: 8px;
  border-radius: 6px;
  cursor: pointer;
  transition: background 0.3s;
}

.hot-tip-item:hover {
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

.hot-stats {
  display: flex;
  gap: 12px;
  font-size: 12px;
  color: #999;
}

.tip-detail {
  padding: 16px 0;
}

.tip-detail-header {
  margin-bottom: 24px;
}

.detail-image {
  width: 100%;
  max-height: 250px;
  object-fit: cover;
  border-radius: 8px;
  margin-bottom: 16px;
}

.detail-meta {
  margin-bottom: 16px;
}

.tip-detail-content {
  line-height: 1.8;
  color: #333;
}

.tip-detail-content h3 {
  color: #333;
  margin: 24px 0 12px 0;
}

.tools-list {
  margin-bottom: 16px;
}

.tool-tag {
  margin: 4px 4px 4px 0;
}

.notes-list {
  margin-bottom: 16px;
  padding-left: 24px;
}

.notes-list li {
  margin-bottom: 8px;
  color: #666;
}

.step-icon {
  font-size: 16px;
  width: 24px;
  height: 24px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #52c41a;
  color: white;
  border-radius: 50%;
}

.tip-actions {
  margin-top: 24px;
  padding-top: 24px;
  border-top: 1px solid #f0f0f0;
  display: flex;
  gap: 12px;
}
</style>