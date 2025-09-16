<template>
  <div class="training-page">
    <div class="container">
      <div class="page-header">
        <h1>🎯 行为训练</h1>
        <p>科学有效的宠物行为训练方法，培养良好习惯</p>
      </div>

      <!-- 训练分类 -->
      <a-card class="category-selector">
        <a-tabs v-model:activeKey="activeCategory" @change="handleCategoryChange">
          <a-tab-pane key="basic" tab="🎓 基础训练" />
          <a-tab-pane key="behavior" tab="🐾 行为纠正" />
          <a-tab-pane key="advanced" tab="🏆 进阶技能" />
          <a-tab-pane key="socialization" tab="👥 社会化训练" />
        </a-tabs>
      </a-card>

      <a-row :gutter="24">
        <a-col :span="16">
          <!-- 训练课程列表 -->
          <div class="training-courses">
            <a-card
                v-for="course in filteredCourses"
                :key="course.id"
                hoverable
                class="course-card"
                @click="showCourseDetail(course)"
            >
              <a-row :gutter="16">
                <a-col :span="6">
                  <div class="course-image-container">
                    <img :src="course.image" :alt="course.title" class="course-image" />
                    <div class="difficulty-badge">
                      <a-tag :color="getDifficultyColor(course.difficulty)">
                        {{ course.difficulty }}
                      </a-tag>
                    </div>
                  </div>
                </a-col>
                <a-col :span="18">
                  <div class="course-content">
                    <div class="course-header">
                      <h3>{{ course.title }}</h3>
                      <div class="course-meta">
                        <span>⏱️ {{ course.duration }}</span>
                        <span>📊 {{ course.successRate }}% 成功率</span>
                        <span>👥 {{ course.students }} 人学习</span>
                      </div>
                    </div>
                    <p class="course-description">{{ course.description }}</p>
                    <div class="course-tags">
                      <a-tag v-for="tag in course.tags" :key="tag" size="small">{{ tag }}</a-tag>
                    </div>
                    <div class="course-progress">
                      <span>训练进度:</span>
                      <a-progress
                          :percent="course.progress"
                          size="small"
                          :stroke-color="course.progress === 100 ? '#52c41a' : '#1890ff'"
                      />
                    </div>
                  </div>
                </a-col>
              </a-row>
            </a-card>
          </div>
        </a-col>

        <a-col :span="8">
          <!-- 训练技巧 -->
          <a-card title="💡 训练小技巧" class="sidebar-card">
            <div class="training-tips">
              <a-collapse ghost>
                <a-collapse-panel v-for="tip in trainingTips" :key="tip.id" :header="tip.title">
                  <p>{{ tip.content }}</p>
                  <div v-if="tip.steps" class="tip-steps">
                    <h5>具体步骤:</h5>
                    <ol>
                      <li v-for="step in tip.steps" :key="step">{{ step }}</li>
                    </ol>
                  </div>
                </a-collapse-panel>
              </a-collapse>
            </div>
          </a-card>
        </a-col>
      </a-row>

      <!-- 课程详情模态框 -->
      <a-modal
          v-model:open="courseModalVisible"
          :title="selectedCourse?.title"
          width="900px"
          :footer="null"
      >
        <div v-if="selectedCourse" class="course-detail">
          <div class="course-detail-header">
            <img :src="selectedCourse.image" :alt="selectedCourse.title" class="detail-image" />
            <div class="detail-meta">
              <a-descriptions :column="2" bordered size="small">
                <a-descriptions-item label="难度等级">
                  <a-tag :color="getDifficultyColor(selectedCourse.difficulty)">
                    {{ selectedCourse.difficulty }}
                  </a-tag>
                </a-descriptions-item>
                <a-descriptions-item label="训练时长">{{ selectedCourse.duration }}</a-descriptions-item>
                <a-descriptions-item label="成功率">{{ selectedCourse.successRate }}%</a-descriptions-item>
                <a-descriptions-item label="适用对象">{{ selectedCourse.suitableFor }}</a-descriptions-item>
              </a-descriptions>
            </div>
          </div>

          <div class="course-detail-content">
            <h3>🎯 训练目标</h3>
            <p>{{ selectedCourse.objective }}</p>

            <h3>📋 训练准备</h3>
            <ul>
              <li v-for="prep in selectedCourse.preparation" :key="prep">{{ prep }}</li>
            </ul>

            <h3>📚 训练步骤</h3>
            <a-steps direction="vertical" :current="selectedCourse.steps.length">
              <a-step
                  v-for="(step, index) in selectedCourse.steps"
                  :key="index"
                  :title="`第 ${index + 1} 步`"
                  :description="step.description"
              >
                <template #icon>
                  <div class="step-icon">{{ step.icon }}</div>
                </template>
              </a-step>
            </a-steps>

            <h3>⚠️ 注意事项</h3>
            <ul>
              <li v-for="note in selectedCourse.notes" :key="note">{{ note }}</li>
            </ul>
          </div>

          <div class="course-actions">
            <a-button type="primary" @click="startTraining(selectedCourse)">
              开始训练
            </a-button>
            <a-button @click="addToSchedule(selectedCourse)">
              加入计划
            </a-button>
          </div>
        </div>
      </a-modal>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const activeCategory = ref('basic')
const courseModalVisible = ref(false)
const selectedCourse = ref(null)

const coursesData = ref([
  {
    id: 1,
    title: '基础坐下训练',
    category: 'basic',
    difficulty: '简单',
    duration: '1-2周',
    successRate: 95,
    students: 1234,
    progress: 0,
    image: '/placeholder.svg?height=120&width=180',
    description: '教会宠物基本的坐下指令，是所有训练的基础',
    tags: ['基础指令', '必学技能', '适合新手'],
    suitableFor: '所有年龄段宠物',
    objective: '让宠物能够在听到"坐下"指令时立即执行，并保持姿势直到下一个指令。',
    preparation: [
      '准备宠物喜欢的小零食',
      '选择安静、无干扰的训练环境',
      '确保宠物处于饥饿状态（训练前2-3小时不喂食）',
      '准备充足的耐心和时间'
    ],
    steps: [
      {
        icon: '🍖',
        description: '手持零食，让宠物看到并闻到，吸引注意力'
      },
      {
        icon: '☝️',
        description: '将零食从宠物鼻子前方缓慢向上移动到头顶上方'
      },
      {
        icon: '🐕',
        description: '当宠物自然坐下时，立即说"坐下"并给予零食奖励'
      },
      {
        icon: '🔄',
        description: '重复练习，逐渐减少零食引导，增加口令'
      },
      {
        icon: '✅',
        description: '当宠物能够仅凭口令坐下时，训练成功'
      }
    ],
    notes: [
      '每次训练时间不要超过15分钟',
      '保持积极正面的态度',
      '不要在宠物疲惫或兴奋时训练',
      '奖励要及时，在宠物执行动作的瞬间给予'
    ]
  }
])

const trainingTips = ref([
  {
    id: 1,
    title: '正向强化的重要性',
    content: '使用奖励而非惩罚来训练宠物，效果更好且能建立信任关系。',
    steps: [
      '及时给予奖励，在宠物做对的瞬间',
      '选择宠物真正喜欢的奖励',
      '保持奖励的一致性',
      '逐渐减少奖励频率'
    ]
  }
])

const filteredCourses = computed(() => {
  return coursesData.value.filter(course => course.category === activeCategory.value)
})

const getDifficultyColor = (difficulty) => {
  const colorMap = {
    '简单': 'green',
    '中等': 'orange',
    '困难': 'red'
  }
  return colorMap[difficulty] || 'default'
}

const handleCategoryChange = (key) => {
  activeCategory.value = key
}

const showCourseDetail = (course) => {
  selectedCourse.value = course
  courseModalVisible.value = true
}

const startTraining = (course) => {
  console.log('开始训练:', course.title)
  course.progress = 10
}

const addToSchedule = (course) => {
  console.log('加入计划:', course.title)
}
</script>

<style scoped>
.training-page {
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

.category-selector {
  margin-bottom: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.training-courses {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.course-card {
  border-radius: 8px;
  transition: all 0.3s;
  cursor: pointer;
}

.course-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.15);
}

.course-image-container {
  position: relative;
}

.course-image {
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

.course-content {
  height: 100%;
  display: flex;
  flex-direction: column;
}

.course-header {
  margin-bottom: 8px;
}

.course-header h3 {
  margin: 0 0 8px 0;
  font-size: 18px;
  color: #333;
}

.course-meta {
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: #999;
}

.course-description {
  color: #666;
  line-height: 1.6;
  margin-bottom: 12px;
  flex: 1;
}

.course-tags {
  margin-bottom: 12px;
}

.course-progress {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 12px;
  color: #666;
}

.sidebar-card {
  margin-bottom: 16px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.training-tips {
  padding: 16px 0;
}

.tip-steps {
  margin-top: 12px;
}

.tip-steps h5 {
  margin-bottom: 8px;
  color: #333;
}

.tip-steps ol {
  padding-left: 20px;
}

.tip-steps li {
  margin-bottom: 4px;
  color: #666;
  font-size: 14px;
}

.course-detail {
  padding: 16px 0;
}

.course-detail-header {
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

.course-detail-content {
  line-height: 1.8;
  color: #333;
}

.course-detail-content h3 {
  color: #333;
  margin: 24px 0 12px 0;
}

.course-detail-content ul {
  margin-bottom: 16px;
  padding-left: 24px;
}

.course-detail-content li {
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

.course-actions {
  margin-top: 24px;
  padding-top: 24px;
  border-top: 1px solid #f0f0f0;
  display: flex;
  gap: 12px;
}
</style>