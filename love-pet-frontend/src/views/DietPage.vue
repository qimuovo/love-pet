<template>
  <div class="diet-page">
    <div class="container">
      <div class="page-header">
        <h1>🍖 饮食指南</h1>
        <p>科学的宠物饮食搭配，让您的爱宠营养均衡，健康成长</p>
      </div>

      <!-- 宠物类型选择 -->
      <a-card class="pet-type-selector">
        <a-radio-group v-model:value="selectedPetType" button-style="solid" size="large">
          <a-radio-button value="cat">🐱 猫咪</a-radio-button>
          <a-radio-button value="dog">🐶 狗狗</a-radio-button>
        </a-radio-group>
      </a-card>

      <!-- 饮食指南内容 -->
      <a-row :gutter="24">
        <a-col :span="16">
          <!-- 营养需求 -->
          <a-card title="📊 营养需求分析" class="content-card">
            <div class="nutrition-analysis">
              <a-row :gutter="16">
                <a-col :span="12" v-for="nutrient in nutritionData" :key="nutrient.name">
                  <div class="nutrient-item">
                    <div class="nutrient-header">
                      <span class="nutrient-icon">{{ nutrient.icon }}</span>
                      <span class="nutrient-name">{{ nutrient.name }}</span>
                    </div>
                    <a-progress
                        :percent="nutrient.percentage"
                        :stroke-color="nutrient.color"
                        :show-info="false"
                    />
                    <div class="nutrient-info">
                      <span>{{ nutrient.description }}</span>
                      <span class="nutrient-amount">{{ nutrient.amount }}</span>
                    </div>
                  </div>
                </a-col>
              </a-row>
            </div>
          </a-card>

          <!-- 推荐食谱 -->
          <a-card title="🍽️ 推荐食谱" class="content-card">
            <div class="recipes-section">
              <a-tabs v-model:activeKey="activeRecipeTab">
                <a-tab-pane key="daily" tab="日常食谱">
                  <div class="recipe-grid">
                    <div v-for="recipe in dailyRecipes" :key="recipe.id" class="recipe-card">
                      <img :src="recipe.image" :alt="recipe.name" class="recipe-image" />
                      <div class="recipe-content">
                        <h4>{{ recipe.name }}</h4>
                        <p>{{ recipe.description }}</p>
                        <div class="recipe-tags">
                          <a-tag v-for="tag in recipe.tags" :key="tag" size="small">{{ tag }}</a-tag>
                        </div>
                        <a-button type="link" @click="showRecipeDetail(recipe)">查看详情</a-button>
                      </div>
                    </div>
                  </div>
                </a-tab-pane>
                <a-tab-pane key="special" tab="特殊食谱">
                  <div class="recipe-grid">
                    <div v-for="recipe in specialRecipes" :key="recipe.id" class="recipe-card">
                      <img :src="recipe.image" :alt="recipe.name" class="recipe-image" />
                      <div class="recipe-content">
                        <h4>{{ recipe.name }}</h4>
                        <p>{{ recipe.description }}</p>
                        <div class="recipe-tags">
                          <a-tag v-for="tag in recipe.tags" :key="tag" size="small" color="orange">{{ tag }}</a-tag>
                        </div>
                        <a-button type="link" @click="showRecipeDetail(recipe)">查看详情</a-button>
                      </div>
                    </div>
                  </div>
                </a-tab-pane>
              </a-tabs>
            </div>
          </a-card>
        </a-col>

        <a-col :span="8">
          <!-- 喂食计算器 -->
          <a-card title="🧮 喂食量计算器" class="sidebar-card">
            <div class="feeding-calculator">
              <a-form layout="vertical">
                <a-form-item label="宠物体重 (kg)">
                  <a-input-number
                      v-model:value="petWeight"
                      :min="0.5"
                      :max="100"
                      :step="0.1"
                      style="width: 100%"
                  />
                </a-form-item>
                <a-form-item label="活动水平">
                  <a-select v-model:value="activityLevel" style="width: 100%">
                    <a-select-option value="low">低活动量</a-select-option>
                    <a-select-option value="medium">中等活动量</a-select-option>
                    <a-select-option value="high">高活动量</a-select-option>
                  </a-select>
                </a-form-item>
                <a-form-item label="年龄阶段">
                  <a-select v-model:value="ageStage" style="width: 100%">
                    <a-select-option value="puppy">幼体</a-select-option>
                    <a-select-option value="adult">成年</a-select-option>
                    <a-select-option value="senior">老年</a-select-option>
                  </a-select>
                </a-form-item>
                <a-button type="primary" block @click="calculateFeeding">计算喂食量</a-button>
              </a-form>

              <div v-if="feedingResult" class="feeding-result">
                <a-divider />
                <h4>建议喂食量</h4>
                <div class="result-item">
                  <span>每日总量:</span>
                  <span class="result-value">{{ feedingResult.daily }}g</span>
                </div>
                <div class="result-item">
                  <span>每餐分量:</span>
                  <span class="result-value">{{ feedingResult.perMeal }}g</span>
                </div>
                <div class="result-item">
                  <span>建议餐数:</span>
                  <span class="result-value">{{ feedingResult.meals }}餐/天</span>
                </div>
              </div>
            </div>
          </a-card>

          <!-- 营养小贴士 -->
          <a-card title="💡 营养小贴士" class="sidebar-card">
            <div class="nutrition-tips">
              <div v-for="tip in nutritionTips" :key="tip.id" class="tip-item">
                <div class="tip-icon">{{ tip.icon }}</div>
                <div class="tip-content">
                  <h4>{{ tip.title }}</h4>
                  <p>{{ tip.content }}</p>
                </div>
              </div>
            </div>
          </a-card>
        </a-col>
      </a-row>

      <!-- 食谱详情模态框 -->
      <a-modal
          v-model:open="recipeModalVisible"
          :title="selectedRecipe?.name"
          width="700px"
          :footer="null"
      >
        <div v-if="selectedRecipe" class="recipe-detail">
          <img :src="selectedRecipe.image" :alt="selectedRecipe.name" class="recipe-detail-image" />

          <div class="recipe-info">
            <a-descriptions title="食谱信息" :column="2" bordered>
              <a-descriptions-item label="适用对象">{{ selectedRecipe.suitableFor }}</a-descriptions-item>
              <a-descriptions-item label="制作时间">{{ selectedRecipe.cookTime }}</a-descriptions-item>
              <a-descriptions-item label="难度等级">{{ selectedRecipe.difficulty }}</a-descriptions-item>
              <a-descriptions-item label="营养价值">{{ selectedRecipe.nutrition }}</a-descriptions-item>
            </a-descriptions>
          </div>

          <div class="recipe-ingredients">
            <h3>🥘 所需食材</h3>
            <ul>
              <li v-for="ingredient in selectedRecipe.ingredients" :key="ingredient">{{ ingredient }}</li>
            </ul>
          </div>

          <div class="recipe-steps">
            <h3>👩‍🍳 制作步骤</h3>
            <a-steps direction="vertical" size="small" :current="selectedRecipe.steps.length">
              <a-step v-for="(step, index) in selectedRecipe.steps" :key="index" :title="`步骤 ${index + 1}`" :description="step" />
            </a-steps>
          </div>

          <div class="recipe-notes">
            <h3>📝 注意事项</h3>
            <ul>
              <li v-for="note in selectedRecipe.notes" :key="note">{{ note }}</li>
            </ul>
          </div>
        </div>
      </a-modal>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch } from 'vue'

const selectedPetType = ref('cat')
const activeRecipeTab = ref('daily')
const recipeModalVisible = ref(false)
const selectedRecipe = ref(null)

// 喂食计算器相关
const petWeight = ref(5)
const activityLevel = ref('medium')
const ageStage = ref('adult')
const feedingResult = ref(null)

const nutritionData = computed(() => {
  const catNutrition = [
    { name: '蛋白质', icon: '🥩', percentage: 85, color: '#ff4d4f', description: '维持肌肉健康', amount: '26-30%' },
    { name: '脂肪', icon: '🥑', percentage: 60, color: '#52c41a', description: '提供能量', amount: '9-15%' },
    { name: '碳水化合物', icon: '🌾', percentage: 30, color: '#faad14', description: '快速能源', amount: '≤10%' },
    { name: '纤维', icon: '🥬', percentage: 40, color: '#1890ff', description: '促进消化', amount: '2-4%' }
  ]

  const dogNutrition = [
    { name: '蛋白质', icon: '🥩', percentage: 75, color: '#ff4d4f', description: '维持肌肉健康', amount: '18-25%' },
    { name: '脂肪', icon: '🥑', percentage: 50, color: '#52c41a', description: '提供能量', amount: '8-15%' },
    { name: '碳水化合物', icon: '🌾', percentage: 45, color: '#faad14', description: '快速能源', amount: '30-50%' },
    { name: '纤维', icon: '🥬', percentage: 35, color: '#1890ff', description: '促进消化', amount: '2-4%' }
  ]

  return selectedPetType.value === 'cat' ? catNutrition : dogNutrition
})

const dailyRecipes = ref([
  {
    id: 1,
    name: '鸡肉蔬菜餐',
    description: '营养均衡的日常主食，富含优质蛋白质',
    image: '/placeholder.svg?height=120&width=180',
    tags: ['高蛋白', '易消化', '全龄适用'],
    suitableFor: '成年猫咪',
    cookTime: '30分钟',
    difficulty: '简单',
    nutrition: '蛋白质丰富，维生素充足',
    ingredients: [
      '鸡胸肉 200g',
      '胡萝卜 50g',
      '西兰花 30g',
      '糙米 100g',
      '橄榄油 1茶匙'
    ],
    steps: [
      '将鸡胸肉切成小块，用清水煮熟',
      '胡萝卜和西兰花切碎，蒸熟',
      '糙米煮熟晾凉',
      '将所有食材混合，加入橄榄油拌匀',
      '分装保存，每餐适量喂食'
    ],
    notes: [
      '确保鸡肉完全煮熟',
      '蔬菜要切得足够小',
      '可保存3天，需冷藏'
    ]
  }
])

const specialRecipes = ref([
  {
    id: 2,
    name: '减肥低脂餐',
    description: '专为超重宠物设计的低热量营养餐',
    image: '/placeholder.svg?height=120&width=180',
    tags: ['减肥', '低脂', '高纤维'],
    suitableFor: '超重猫咪',
    cookTime: '35分钟',
    difficulty: '中等',
    nutrition: '低脂高纤，控制热量摄入',
    ingredients: [
      '鸡胸肉 100g',
      '白萝卜 100g',
      '冬瓜 80g',
      '燕麦 50g',
      '少量盐'
    ],
    steps: [
      '鸡胸肉水煮，撕成丝',
      '白萝卜和冬瓜切丁煮软',
      '燕麦煮熟',
      '所有食材混合',
      '少量调味即可'
    ],
    notes: [
      '严格控制分量',
      '配合运动效果更佳',
      '需要兽医指导'
    ]
  }
])

const nutritionTips = ref([
  {
    id: 1,
    icon: '💧',
    title: '充足饮水',
    content: '确保宠物每天有充足的清洁饮水，有助于肾脏健康和新陈代谢。'
  },
  {
    id: 2,
    icon: '⏰',
    title: '定时定量',
    content: '建立规律的喂食时间，有助于消化系统健康和体重控制。'
  }
])

const calculateFeeding = () => {
  if (!petWeight.value) return

  let baseCalories = 0

  // 基础代谢率计算
  if (selectedPetType.value === 'cat') {
    baseCalories = 70 * Math.pow(petWeight.value, 0.75)
  } else {
    baseCalories = 95 * Math.pow(petWeight.value, 0.75)
  }

  // 活动水平调整
  const activityMultiplier = {
    low: 1.2,
    medium: 1.4,
    high: 1.6
  }

  // 年龄阶段调整
  const ageMultiplier = {
    puppy: 2.0,
    adult: 1.0,
    senior: 0.8
  }

  const totalCalories = baseCalories * activityMultiplier[activityLevel.value] * ageMultiplier[ageStage.value]

  // 假设每克干粮约4卡路里
  const dailyAmount = Math.round(totalCalories / 4)

  // 根据年龄确定餐数
  const mealsPerDay = ageStage.value === 'puppy' ? 4 : ageStage.value === 'adult' ? 2 : 3
  const perMealAmount = Math.round(dailyAmount / mealsPerDay)

  feedingResult.value = {
    daily: dailyAmount,
    perMeal: perMealAmount,
    meals: mealsPerDay
  }
}

const showRecipeDetail = (recipe) => {
  selectedRecipe.value = recipe
  recipeModalVisible.value = true
}

// 监听宠物类型变化，重置计算结果
watch(selectedPetType, () => {
  feedingResult.value = null
})
</script>

<style scoped>
.diet-page {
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

.pet-type-selector {
  margin-bottom: 24px;
  text-align: center;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.content-card,
.sidebar-card {
  margin-bottom: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.nutrition-analysis {
  padding: 16px 0;
}

.nutrient-item {
  padding: 16px;
  background: #fafafa;
  border-radius: 8px;
  margin-bottom: 16px;
}

.nutrient-header {
  display: flex;
  align-items: center;
  margin-bottom: 8px;
}

.nutrient-icon {
  font-size: 20px;
  margin-right: 8px;
}

.nutrient-name {
  font-weight: bold;
  color: #333;
}

.nutrient-info {
  display: flex;
  justify-content: space-between;
  margin-top: 8px;
  font-size: 12px;
  color: #666;
}

.nutrient-amount {
  font-weight: bold;
  color: #1890ff;
}

.recipe-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 16px;
  margin-top: 16px;
}

.recipe-card {
  border: 1px solid #f0f0f0;
  border-radius: 8px;
  overflow: hidden;
  transition: all 0.3s;
}

.recipe-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0,0,0,0.15);
}

.recipe-image {
  width: 100%;
  height: 120px;
  object-fit: cover;
}

.recipe-content {
  padding: 16px;
}

.recipe-content h4 {
  margin: 0 0 8px 0;
  color: #333;
}

.recipe-content p {
  color: #666;
  font-size: 14px;
  margin-bottom: 12px;
}

.recipe-tags {
  margin-bottom: 12px;
}

.feeding-calculator {
  padding: 16px 0;
}

.feeding-result {
  background: #f6ffed;
  padding: 16px;
  border-radius: 8px;
  border: 1px solid #b7eb8f;
}

.feeding-result h4 {
  margin: 0 0 12px 0;
  color: #333;
}

.result-item {
  display: flex;
  justify-content: space-between;
  margin-bottom: 8px;
  font-size: 14px;
}

.result-value {
  font-weight: bold;
  color: #52c41a;
}

.nutrition-tips {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.tip-item {
  display: flex;
  align-items: flex-start;
  padding: 12px;
  background: #f0f9ff;
  border-radius: 8px;
}

.tip-icon {
  font-size: 20px;
  margin-right: 12px;
  margin-top: 2px;
}

.tip-content h4 {
  margin: 0 0 4px 0;
  color: #333;
  font-size: 14px;
}

.tip-content p {
  margin: 0;
  color: #666;
  font-size: 12px;
  line-height: 1.4;
}

.recipe-detail {
  padding: 16px 0;
}

.recipe-detail-image {
  width: 100%;
  border-radius: 8px;
  margin-bottom: 16px;
}

.recipe-info {
  margin-bottom: 24px;
}

.recipe-ingredients,
.recipe-steps,
.recipe-notes {
  margin-bottom: 24px;
}

.recipe-ingredients h3,
.recipe-steps h3,
.recipe-notes h3 {
  color: #333;
  margin-bottom: 12px;
}

.recipe-ingredients ul,
.recipe-notes ul {
  padding-left: 20px;
}

.recipe-ingredients li,
.recipe-notes li {
  margin-bottom: 8px;
  color: #666;
}
</style>