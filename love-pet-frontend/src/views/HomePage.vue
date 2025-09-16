<template>
  <div class="home-page">
    <div class="container">
      <!-- 轮播图区域 -->
      <div class="carousel-section">
        <a-carousel
            autoplay
            :dots="true"
            effect="fade"
            :autoplaySpeed="2000"
        >
        <template #prevArrow>
          <left-circle-outlined class="custom-arrow arrow-left" />
        </template>
        <template #nextArrow>
          <right-circle-outlined class="custom-arrow arrow-right" />
        </template>

        <div v-for="(slide, index) in carouselData" :key="index">
          <div class="carousel-item" :style="{ backgroundImage: `url(${slide.picture})` }">
            <div class="carousel-content">
              <h2>{{ slide.title }}</h2>
              <p>{{ slide.description }}</p>
            </div>
          </div>
        </div>
        </a-carousel>

      </div>

      <!-- 萌宠热度排行榜 -->
      <div class="ranking-section">
        <a-row :gutter="24">
          <a-col :span="16">
            <a-card title="🏆 本周萌宠热度排行榜" class="ranking-card">
              <div class="ranking-list">
                <div
                    v-for="(pet, index) in petRanking"
                    :key="pet.id"
                    class="ranking-item"
                    :class="{ 'top-three': index < 3 }"
                >
                  <div class="rank-number">
                    <span v-if="index === 0" class="gold">👑</span>
                    <span v-else-if="index === 1" class="silver">🥈</span>
                    <span v-else-if="index === 2" class="bronze">🥉</span>
                    <span v-else class="normal">{{ index + 1 }}</span>
                  </div>
                  <div class="pet-avatar">
                    <a-avatar :size="50" :src="pet.avatar" />
                  </div>
                  <div class="pet-info">
                    <h4>{{ pet.name }}</h4>
                    <p>{{ pet.breed }} · {{ pet.age }}</p>
                  </div>
                  <div class="pet-stats">
                    <div class="stat-item">
                      <span class="stat-value">{{ pet.likes }}</span>
                      <span class="stat-label">❤️ 喜欢</span>
                    </div>
                    <div class="stat-item">
                      <span class="stat-value">{{ pet.views }}</span>
                      <span class="stat-label">👀 浏览</span>
                    </div>
                  </div>
                </div>
              </div>
            </a-card>
          </a-col>

          <a-col :span="8">
            <a-card title="📊 数据统计" class="stats-card">
              <div class="stats-grid">
                <div class="stat-box">
                  <div class="stat-icon">🐱</div>
                  <div class="stat-number">1,234</div>
                  <div class="stat-text">注册猫咪</div>
                </div>
                <div class="stat-box">
                  <div class="stat-icon">🐶</div>
                  <div class="stat-number">2,567</div>
                  <div class="stat-text">注册狗狗</div>
                </div>
                <div class="stat-box">
                  <div class="stat-icon">👥</div>
                  <div class="stat-number">8,901</div>
                  <div class="stat-text">活跃用户</div>
                </div>
                <div class="stat-box">
                  <div class="stat-icon">📝</div>
                  <div class="stat-number">15,678</div>
                  <div class="stat-text">分享帖子</div>
                </div>
              </div>
            </a-card>

            <a-card title="🔥 热门话题" class="hot-topics-card" style="margin-top: 16px;">
              <div class="topic-list">
                <a-tag v-for="topic in hotTopics" :key="topic" color="orange" class="topic-tag">
                  {{ topic }}
                </a-tag>
              </div>
            </a-card>
          </a-col>
        </a-row>
      </div>

      <!-- 快速导航 -->
      <div class="quick-nav-section">
        <h3>🚀 快速导航</h3>
        <a-row :gutter="16">
          <a-col :span="4" v-for="nav in quickNavs" :key="nav.key">
            <a-card hoverable class="nav-card" @click="navigateTo(nav.key)">
              <div class="nav-content">
                <div class="nav-icon">{{ nav.icon }}</div>
                <div class="nav-title">{{ nav.title }}</div>
                <div class="nav-desc">{{ nav.description }}</div>
              </div>
            </a-card>
          </a-col>
        </a-row>
      </div>
    </div>
  </div>
</template>

<script setup>
import {onMounted, ref} from 'vue'
import { useRouter } from 'vue-router'
import {getAllCarouselsUsingGet} from "@/api/carouselController.js";
import {message} from "ant-design-vue";
import { LeftCircleOutlined, RightCircleOutlined } from '@ant-design/icons-vue'

const router = useRouter()

const carouselData = ref([])
const getCarouselList = async () => {
  const res = await getAllCarouselsUsingGet();
  if (res.data.code === 0) {
    carouselData.value = res.data.data.records;
  } else {
    message.error(res.data.message)
  }
}
onMounted(() => {
  getCarouselList();
})

const petRanking = ref([
  {
    id: 1,
    name: '小橘',
    breed: '橘猫',
    age: '2岁',
    avatar: 'https://pic4.zhimg.com/v2-ec49a422d44005eadeab85124bc409a7_r.jpg?source=1940ef5c',
    likes: 2580,
    views: 15420
  },
  {
    id: 2,
    name: '旺财',
    breed: '金毛',
    age: '3岁',
    avatar: 'https://qimuovo-picgo.oss-cn-guangzhou.aliyuncs.com/note/jinmao.jpg',
    likes: 2341,
    views: 13890
  },
  {
    id: 3,
    name: '咪咪',
    breed: '布偶猫',
    age: '1岁',
    avatar: 'https://pic2.zhimg.com/v2-db5864a83160f1700fee6d4da08eb32d_r.jpg?source=1940ef5c',
    likes: 2156,
    views: 12670
  },
  {
    id: 4,
    name: '豆豆',
    breed: '泰迪',
    age: '2岁',
    avatar: 'https://qimuovo-picgo.oss-cn-guangzhou.aliyuncs.com/note/taidi.jpg',
    likes: 1987,
    views: 11230
  },
  {
    id: 5,
    name: '雪球',
    breed: '萨摩耶',
    age: '4岁',
    avatar: 'https://qimuovo-picgo.oss-cn-guangzhou.aliyuncs.com/note/samoye.jpg',
    likes: 1876,
    views: 10890
  }
])

const hotTopics = ref([
  '猫咪换毛期护理',
  '狗狗训练技巧',
  '宠物营养搭配',
  '新手养宠指南',
  '宠物疫苗接种',
  '萌宠摄影技巧'
])

const quickNavs = ref([
  {
    key: '/breeds',
    icon: '📚',
    title: '品种百科',
    description: '了解各种宠物品种'
  },
  {
    key: '/health',
    icon: '🏥',
    title: '健康护理',
    description: '专业健康护理知识'
  },
  {
    key: '/diet',
    icon: '🍖',
    title: '饮食指南',
    description: '科学饮食搭配'
  },
  {
    key: '/training',
    icon: '🎯',
    title: '行为训练',
    description: '有效训练方法'
  },
  {
    key: '/care-tips',
    icon: '💡',
    title: '养护技巧',
    description: '实用养护小贴士'
  },
  {
    key: '/community',
    icon: '💬',
    title: '帖子交流',
    description: '与爱宠人士交流'
  }
])

const navigateTo = (path) => {
  router.push(path)
}
</script>

<style scoped>
.home-page {
  padding: 0;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 24px;
}

.carousel-section {
  margin-bottom: 32px;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.carousel-item {
  height: 300px;
  background-size: cover;
  background-position: center;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
}

.carousel-item::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0,0,0,0.4);
}

.carousel-content {
  text-align: center;
  color: white;
  z-index: 1;
  position: relative;
}

.carousel-content h2 {
  font-size: 36px;
  margin-bottom: 16px;
  font-weight: bold;
}

.carousel-content p {
  font-size: 18px;
  margin-bottom: 24px;
  opacity: 0.9;
}

.ranking-section {
  margin-bottom: 32px;
}

.ranking-card,
.stats-card,
.hot-topics-card {
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.ranking-list {
  max-height: 400px;
  overflow-y: auto;
}

.ranking-item {
  display: flex;
  align-items: center;
  padding: 16px;
  border-bottom: 1px solid #f0f0f0;
  transition: all 0.3s;
}

.ranking-item:hover {
  background: #fafafa;
}

.ranking-item.top-three {
  background: linear-gradient(135deg, #fff7e6 0%, #fff2e6 100%);
}

.rank-number {
  width: 40px;
  text-align: center;
  font-size: 18px;
  font-weight: bold;
}

.gold { font-size: 24px; }
.silver, .bronze { font-size: 20px; }
.normal { color: #666; }

.pet-avatar {
  margin: 0 16px;
}

.pet-info {
  flex: 1;
}

.pet-info h4 {
  margin: 0 0 4px 0;
  font-size: 16px;
  color: #333;
}

.pet-info p {
  margin: 0;
  color: #666;
  font-size: 14px;
}

.pet-stats {
  display: flex;
  gap: 16px;
}

.stat-item {
  text-align: center;
}

.stat-value {
  display: block;
  font-weight: bold;
  color: #1890ff;
}

.stat-label {
  font-size: 12px;
  color: #666;
}

.stats-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
}

.stat-box {
  text-align: center;
  padding: 16px;
  background: #fafafa;
  border-radius: 8px;
}

.stat-icon {
  font-size: 24px;
  margin-bottom: 8px;
}

.stat-number {
  font-size: 20px;
  font-weight: bold;
  color: #1890ff;
  margin-bottom: 4px;
}

.stat-text {
  font-size: 12px;
  color: #666;
}

.topic-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.topic-tag {
  margin: 0;
  cursor: pointer;
}

.quick-nav-section h3 {
  text-align: center;
  margin-bottom: 24px;
  font-size: 24px;
  color: #333;
}

.nav-card {
  text-align: center;
  cursor: pointer;
  transition: all 0.3s;
  border-radius: 8px;
}

.nav-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.15);
}

.nav-content {
  padding: 16px 8px;
}

.nav-icon {
  font-size: 32px;
  margin-bottom: 12px;
}

.nav-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 8px;
  color: #333;
}

.nav-desc {
  font-size: 12px;
  color: #666;
}

.custom-arrow {
  font-size: 32px;
  color: white;
  position: absolute;
  top: 50%;
  transform: translateY(-50%);
  z-index: 2;
  cursor: pointer;
  opacity: 0.7;
  transition: opacity 0.3s;
}
.arrow-left {
  left: 16px;
}
.arrow-right {
  right: 16px;
}
.custom-arrow:hover {
  opacity: 1;
}
</style>