<template>
  <div class="breeds-management">
    <div class="page-header">
      <h2>品种管理</h2>
      <div class="header-actions">
        <a-space>
          <a-select
            v-model:value="filterType"
            placeholder="宠物类型"
            style="width: 120px"
            @change="handleFilterChange"
          >
            <a-select-option value="">全部类型</a-select-option>
            <a-select-option value="cat">猫咪</a-select-option>
            <a-select-option value="dog">狗狗</a-select-option>
          </a-select>
          <a-select
            v-model:value="filterSize"
            placeholder="体型"
            style="width: 120px"
            @change="handleFilterChange"
          >
            <a-select-option value="">全部体型</a-select-option>
            <a-select-option value="small">小型</a-select-option>
            <a-select-option value="medium">中型</a-select-option>
            <a-select-option value="large">大型</a-select-option>
          </a-select>
          <a-input-search
            v-model:value="searchKeyword"
            placeholder="搜索品种名称"
            style="width: 200px"
            @search="handleSearch"
          />
          <a-button type="primary" @click="showAddModal">
            <PlusOutlined /> 添加品种
          </a-button>
        </a-space>
      </div>
    </div>

    <a-table
      :columns="columns"
      :data-source="filteredBreeds"
      :pagination="pagination"
      :loading="loading"
      @change="handleTableChange"
      rowKey="id"
    >
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'avatar'">
          <img :src="record.avatar" :alt="record.name" class="breed-avatar" />
        </template>
        <template v-if="column.key === 'category'">
          <a-tag :color="record.category === 'cat' ? 'orange' : 'blue'">
            {{ record.category === 'cat' ? '🐱 猫咪' : '🐶 狗狗' }}
          </a-tag>
        </template>
        <template v-if="column.key === 'beginner'">
          <a-tag :color="record.beginner ? 'green' : 'red'">
            {{ record.beginner ? '适合' : '不适合' }}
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
              title="确定要删除这个品种吗？"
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

    <!-- 添加/编辑品种模态框 -->
    <a-modal
      :title="isEdit ? '编辑品种' : '添加品种'"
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
          <a-col :span="12">
            <a-form-item label="品种名称" name="name">
              <a-input v-model:value="formData.name" placeholder="请输入品种名称" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="宠物类型" name="category">
              <a-select v-model:value="formData.category" placeholder="请选择宠物类型">
                <a-select-option value="cat">猫咪</a-select-option>
                <a-select-option value="dog">狗狗</a-select-option>
              </a-select>
            </a-form-item>
          </a-col>
        </a-row>
        <a-row :gutter="16">
          <a-col :span="8">
            <a-form-item label="体型" name="size">
              <a-select v-model:value="formData.size" placeholder="请选择体型">
                <a-select-option value="small">小型</a-select-option>
                <a-select-option value="medium">中型</a-select-option>
                <a-select-option value="large">大型</a-select-option>
              </a-select>
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item label="护理难度" name="careLevel">
              <a-select v-model:value="formData.careLevel" placeholder="请选择护理难度">
                <a-select-option value="简单">简单</a-select-option>
                <a-select-option value="中等">中等</a-select-option>
                <a-select-option value="困难">困难</a-select-option>
              </a-select>
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item label="适合新手" name="beginner">
              <a-select v-model:value="formData.beginner" placeholder="是否适合新手">
                <a-select-option :value="true">适合</a-select-option>
                <a-select-option :value="false">不适合</a-select-option>
              </a-select>
            </a-form-item>
          </a-col>
        </a-row>
        <a-row :gutter="16">
          <a-col :span="12">
            <a-form-item label="性格" name="temperament">
              <a-input v-model:value="formData.temperament" placeholder="请输入性格特点" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="寿命" name="lifespan">
              <a-input v-model:value="formData.lifespan" placeholder="请输入寿命，如12-15年" />
            </a-form-item>
          </a-col>
        </a-row>
        <a-form-item label="图片链接" name="avatar">
          <a-input v-model:value="formData.avatar" placeholder="请输入图片链接" />
        </a-form-item>
        <a-form-item label="简介" name="description">
          <a-textarea v-model:value="formData.description" placeholder="请输入品种简介" :rows="3" />
        </a-form-item>
        <a-form-item label="品种特点" name="characteristics">
          <a-textarea v-model:value="formData.characteristics" placeholder="请输入品种特点" :rows="3" />
        </a-form-item>
        <a-form-item label="护理要点" name="careTip">
          <a-textarea v-model:value="careTipsText" placeholder="请输入护理要点，每行一个要点" :rows="4" />
        </a-form-item>
        <a-form-item label="健康注意事项" name="healthNote">
          <a-textarea v-model:value="formData.healthNote" placeholder="请输入健康注意事项" :rows="3" />
        </a-form-item>
      </a-form>
    </a-modal>

    <!-- 品种详情模态框 -->
    <a-modal
      title="品种详情"
      :visible="detailModalVisible"
      @cancel="detailModalVisible = false"
      :footer="null"
      width="800px"
    >
      <div v-if="selectedBreed" class="breed-detail">
        <a-row :gutter="24">
          <a-col :span="10">
            <img :src="selectedBreed.avatar" :alt="selectedBreed.name" class="detail-avatar" />
          </a-col>
          <a-col :span="14">
            <a-descriptions :column="1" bordered size="small">
              <a-descriptions-item label="品种名称">{{ selectedBreed.name }}</a-descriptions-item>
              <a-descriptions-item label="宠物类型">
                {{ selectedBreed.category === 'cat' ? '猫咪' : '狗狗' }}
              </a-descriptions-item>
              <a-descriptions-item label="体型">{{ selectedBreed.size }}型</a-descriptions-item>
              <a-descriptions-item label="性格">{{ selectedBreed.temperament }}</a-descriptions-item>
              <a-descriptions-item label="护理难度">{{ selectedBreed.careLevel }}</a-descriptions-item>
              <a-descriptions-item label="寿命">{{ selectedBreed.lifespan }}</a-descriptions-item>
              <a-descriptions-item label="适合新手">
                {{ selectedBreed.beginner ? '是' : '否' }}
              </a-descriptions-item>
            </a-descriptions>
          </a-col>
        </a-row>

        <a-divider />

        <div class="detail-content">
          <h3>品种简介</h3>
          <p>{{ selectedBreed.description }}</p>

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
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { message } from 'ant-design-vue'
import { PlusOutlined, EditOutlined, DeleteOutlined, EyeOutlined } from '@ant-design/icons-vue'
import {
  createBreedUsingPost,
  deleteBreedUsingDelete,
  getAllBreedsUsingGet,
  updateBreedUsingPut
} from "@/api/breedController.js";

const columns = [
  {
    title: 'ID',
    dataIndex: 'id',
    key: 'id',
    width: 60
  },
  {
    title: '图片',
    dataIndex: 'avatar',
    key: 'avatar',
    width: 100
  },
  {
    title: '品种名称',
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
    title: '体型',
    dataIndex: 'size',
    key: 'size',
    width: 80
  },
  {
    title: '性格',
    dataIndex: 'temperament',
    key: 'temperament'
  },
  {
    title: '护理难度',
    dataIndex: 'careLevel',
    key: 'careLevel',
    width: 100
  },
  {
    title: '适合新手',
    dataIndex: 'beginner',
    key: 'beginner',
    width: 100
  },
  {
    title: '操作',
    key: 'action',
    width: 220,
    fixed: 'right'
  }
]

const breedsData = ref([])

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
const selectedBreed = ref(null)

const filterType = ref('')
const filterSize = ref('')
const searchKeyword = ref('')

const formData = reactive({
  id: null,
  name: '',
  category: '',
  size: '',
  temperament: '',
  careLevel: '',
  lifespan: '',
  beginner: true,
  avatar: '',
  description: '',
  characteristics: '',
  careTip: [],
  healthNote: ''
})

const careTipsText = ref('')

const rules = {
  name: [{ required: true, message: '请输入品种名称', trigger: 'blur' }],
  category: [{ required: true, message: '请选择宠物类型', trigger: 'change' }],
  size: [{ required: true, message: '请选择体型', trigger: 'change' }],
  temperament: [{ required: true, message: '请输入性格特点', trigger: 'blur' }],
  careLevel: [{ required: true, message: '请选择护理难度', trigger: 'change' }],
  lifespan: [{ required: true, message: '请输入寿命', trigger: 'blur' }],
  avatar: [{ required: true, message: '请输入图片链接', trigger: 'blur' }],
  description: [{ required: true, message: '请输入品种简介', trigger: 'blur' }],
  characteristics: [{ required: true, message: '请输入品种特点', trigger: 'blur' }],
  healthNote: [{ required: true, message: '请输入健康注意事项', trigger: 'blur' }]
}

const filteredBreeds = computed(() => {
  let filtered = breedsData.value

  if (filterType.value) {
    filtered = filtered.filter(breed => breed.category === filterType.value)
  }

  if (filterSize.value) {
    filtered = filtered.filter(breed => breed.size === filterSize.value)
  }

  if (searchKeyword.value) {
    filtered = filtered.filter(breed => 
      breed.name.toLowerCase().includes(searchKeyword.value.toLowerCase())
    )
  }

  return filtered
})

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
  formData.name = record.name
  formData.category = record.category
  formData.size = record.size
  formData.temperament = record.temperament
  formData.careLevel = record.careLevel
  formData.lifespan = record.lifespan
  formData.beginner = record.beginner
  formData.avatar = record.avatar
  formData.description = record.description
  formData.characteristics = record.characteristics
  formData.careTip = [...record.careTip]
  formData.healthNote = record.healthNote
  careTipsText.value = record.careTip.join('\n')
  modalVisible.value = true
}

const showDetailModal = (record) => {
  selectedBreed.value = record
  detailModalVisible.value = true
}

const resetFormData = () => {
  formData.id = null
  formData.name = ''
  formData.category = ''
  formData.size = ''
  formData.temperament = ''
  formData.careLevel = ''
  formData.lifespan = ''
  formData.beginner = true
  formData.avatar = ''
  formData.description = ''
  formData.characteristics = ''
  formData.careTip = []
  formData.healthNote = ''
  careTipsText.value = ''
}

const handleModalOk = async () => {
  try {
    modalLoading.value = true
    
    // 处理护理要点
    formData.careTip = careTipsText.value.split('\n').filter(tip => tip.trim())
    
    if (isEdit.value) {
      // 编辑现有品种
      const res = await updateBreedUsingPut(formData);
      if (res.data.data) {
        message.success('品种更新成功')
      } else {
        message.error("品种更新失败")
      }
    } else {
      // 添加新品种
      const res = await createBreedUsingPost(formData);
      if (res.data.data) {
        message.success('品种添加成功')
      } else {
        message.error("品种添加失败")
      }
    }
    await getList();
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
    const res = await deleteBreedUsingDelete({id: id});
    if (res.data.data) {
      message.success('品种删除成功')
    } else {
      message.error('品种删除失败')
    }
    await getList();
  } catch (error) {
    message.error('删除失败，请重试')
  } finally {
    loading.value = false
  }
}

const getList = async () => {
  const res = await getAllBreedsUsingGet();
  if (res.data.code === 0) {
    breedsData.value = res.data.data.records;
    pagination.total = res.data.data.total;
  } else {
    message.error(res.data.message)
  }
}

onMounted(() => {
  getList();
})
</script>

<style scoped>
.breeds-management {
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

.breed-avatar {
  width: 60px;
  height: 60px;
  object-fit: cover;
  border-radius: 4px;
}

.detail-avatar {
  width: 100%;
  border-radius: 8px;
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
