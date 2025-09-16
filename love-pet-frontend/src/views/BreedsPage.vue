<template>
  <div class="breeds-page">
    <div class="container">
      <div class="page-header">
        <h1>🐾 品种百科</h1>
        <p>了解各种宠物品种的特点、习性和护理要点</p>
      </div>

      <!-- 筛选器 -->
      <a-card class="filter-card">
        <a-row :gutter="16" align="middle">
          <a-col :span="6">
            <a-select v-model:value="selectedType" placeholder="选择宠物类型" style="width: 100%">
              <a-select-option value="">全部类型</a-select-option>
              <a-select-option v-for="item in petsData" :key="item.code" :value="item.code">
                {{ item.name }}
              </a-select-option>
            </a-select>
          </a-col>
          <a-col :span="6">
            <a-select v-model:value="selectedSize" placeholder="选择体型" style="width: 100%">
              <a-select-option value="">全部体型</a-select-option>
              <a-select-option v-for="item in sizeData" :key="item.code" :value="item.code">
                {{ item.name }}
              </a-select-option>
            </a-select>
          </a-col>
          <a-col :span="8">
            <a-input-search
                v-model:value="searchKeyword"
                placeholder="搜索品种名称..."
                @search="handleSearch"
            />
          </a-col>
          <a-col :span="4">
            <a-button @click="resetFilters">重置筛选</a-button>
          </a-col>
        </a-row>
      </a-card>

      <!-- 品种列表 -->
      <div class="breeds-grid">
        <a-row :gutter="[24, 24]">
          <a-col :span="8" v-for="breed in filteredBreeds" :key="breed.id">
            <a-card hoverable class="breed-card" @click="showBreedDetail(breed)">
              <template #cover>
                <img :src="breed.avatar" :alt="breed.name" class="breed-avatar" />
              </template>
              <a-card-meta>
                <template #title>
                  <div class="breed-title">
                    {{ breed.name }}
                    <a-tag :color="breed.type === 'cat' ? 'orange' : 'blue'">
                      {{ breed.type === 'cat' ? '🐱 猫咪' : '🐶 狗狗' }}
                    </a-tag>
                  </div>
                </template>
                <template #description>
                  <div class="breed-info">
                    <p>{{ breed.description }}</p>
                    <div class="breed-tags">
                      <a-tag>{{ breed.size }}型</a-tag>
                      <a-tag>{{ breed.temperament }}</a-tag>
                      <a-tag>护理难度: {{ breed.careLevel }}</a-tag>
                    </div>
                  </div>
                </template>
              </a-card-meta>
            </a-card>
          </a-col>
        </a-row>
      </div>

      <!-- 品种详情模态框 -->
      <a-modal
          v-model:open="detailModalVisible"
          :title="selectedBreed?.name"
          width="800px"
          :footer="null"
      >
        <div v-if="selectedBreed" class="breed-detail">
          <a-row :gutter="24">
            <a-col :span="10">
              <img :src="selectedBreed.avatar" :alt="selectedBreed.name" class="detail-avatar" />
            </a-col>
            <a-col :span="14">
              <div class="detail-info">
                <h3>基本信息</h3>
                <a-descriptions :column="1" bordered size="small">
                  <a-descriptions-item label="品种类型">
                    {{ selectedBreed.type === 'cat' ? '猫咪' : '狗狗' }}
                  </a-descriptions-item>
                  <a-descriptions-item label="体型">{{ selectedBreed.size }}型</a-descriptions-item>
                  <a-descriptions-item label="性格">{{ selectedBreed.temperament }}</a-descriptions-item>
                  <a-descriptions-item label="护理难度">{{ selectedBreed.careLevel }}</a-descriptions-item>
                  <a-descriptions-item label="寿命">{{ selectedBreed.lifespan }}</a-descriptions-item>
                  <a-descriptions-item label="适合新手">
                    {{ selectedBreed.beginner ? '是' : '否' }}
                  </a-descriptions-item>
                </a-descriptions>
              </div>
            </a-col>
          </a-row>

          <a-divider />

          <div class="detail-content">
            <h3>品种特点</h3>
            <p>{{ selectedBreed.characteristics }}</p>

            <h3>护理要点</h3>
            <ul>
              <li v-for="tip in selectedBreed.careTip" :key="tip">{{ tip }}</li>
            </ul>

            <h3>健康注意事项</h3>
            <p>{{ selectedBreed.healthNote }}</p>
          </div>
        </div>
      </a-modal>
    </div>
  </div>
</template>

<script setup>
import {ref, computed, onMounted} from 'vue'
import {getAllBreedsUsingGet} from "@/api/breedController.js";
import {message} from "ant-design-vue";
import {getPetCategoriesUsingGet, getSizeCategoriesUsingGet} from "@/api/categoryController.js";

const selectedType = ref('')
const selectedSize = ref('')
const searchKeyword = ref('')
const detailModalVisible = ref(false)
const selectedBreed = ref(null)

const breedsData = ref([])
const petsData = ref([])
const sizeData = ref([])

const filteredBreeds = computed(() => {
  return breedsData.value.filter(breed => {
    const typeMatch = !selectedType.value || breed.category === selectedType.value
    const sizeMatch = !selectedSize.value || breed.size === selectedSize.value
    const keywordMatch = !searchKeyword.value ||
        breed.name.toLowerCase().includes(searchKeyword.value.toLowerCase())

    return typeMatch && sizeMatch && keywordMatch
  })
})

const handleSearch = () => {
  // 搜索逻辑已在computed中处理
}

const resetFilters = () => {
  selectedType.value = ''
  selectedSize.value = ''
  searchKeyword.value = ''
}

const showBreedDetail = (breed) => {
  selectedBreed.value = breed
  detailModalVisible.value = true
}

const getList = async () => {
  const res = await getAllBreedsUsingGet();
  if (res.data.code === 0) {
    breedsData.value = res.data.data.records;
  } else {
    message.error(res.data.message)
  }
}
const getPetsData = async () => {
  const res = await getPetCategoriesUsingGet();
  if (res.data.code === 0) {
    petsData.value = res.data.data;
  } else {
    message.error(res.data.message)
  }
}
const getSizeData = async () => {
  const res = await getSizeCategoriesUsingGet();
  if (res.data.code === 0) {
    sizeData.value = res.data.data;
  } else {
    message.error(res.data.message)
  }
}

onMounted(() => {
  getList();
  getPetsData();
  getSizeData();
})

</script>

<style scoped>
.breeds-page {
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

.filter-card {
  margin-bottom: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.breeds-grid {
  margin-bottom: 32px;
}

.breed-card {
  border-radius: 8px;
  overflow: hidden;
  transition: all 0.3s;
  cursor: pointer;
}

.breed-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.15);
}

.breed-avatar {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.breed-title {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.breed-info p {
  margin-bottom: 12px;
  color: #666;
}

.breed-tags {
  display: flex;
  gap: 4px;
  flex-wrap: wrap;
}

.breed-detail {
  padding: 16px 0;
}

.detail-avatar {
  width: 100%;
  border-radius: 8px;
}

.detail-info h3 {
  margin-bottom: 16px;
  color: #333;
}

.detail-content {
  margin-top: 16px;
}

.detail-content h3 {
  margin: 24px 0 12px 0;
  color: #333;
}

.detail-content ul {
  padding-left: 20px;
}

.detail-content li {
  margin-bottom: 8px;
  color: #666;
}
</style>