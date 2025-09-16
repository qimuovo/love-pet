<template>
  <div class="categories-management">
    <div class="page-header">
      <h2>健康分类管理</h2>
      <a-button type="primary" @click="showAddModal">
        <PlusOutlined /> 添加分类
      </a-button>
    </div>

    <a-table
      :columns="columns"
      :data-source="categoriesData"
      :loading="loading"
      rowKey="id"
    >
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'action'">
          <a-space>
            <a-button type="primary" size="small" @click="showEditModal(record)">
              <EditOutlined /> 编辑
            </a-button>
            <a-popconfirm
              title="确定要删除这个分类吗？"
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

    <!-- 添加/编辑分类模态框 -->
    <a-modal
      :title="isEdit ? '编辑分类' : '添加分类'"
      :visible="modalVisible"
      @ok="handleModalOk"
      @cancel="handleModalCancel"
      :confirmLoading="modalLoading"
    >
      <a-form
        :model="formData"
        :rules="rules"
        ref="formRef"
        layout="vertical"
      >
        <a-form-item label="分类代码" name="code">
          <a-input v-model:value="formData.code" placeholder="请输入分类代码，如prevention、treatment" />
        </a-form-item>
        <a-form-item label="分类名称" name="name">
          <a-input v-model:value="formData.name" placeholder="请输入分类名称，如疾病预防、治疗护理" />
        </a-form-item>
        <a-form-item label="图标" name="icon">
          <a-input v-model:value="formData.icon" placeholder="请输入图标，如🛡️、💊" />
        </a-form-item>
        <a-form-item label="描述" name="description">
          <a-textarea v-model:value="formData.description" placeholder="请输入分类描述" :rows="3" />
        </a-form-item>
      </a-form>
    </a-modal>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { message } from 'ant-design-vue'
import { PlusOutlined, EditOutlined, DeleteOutlined } from '@ant-design/icons-vue'
import {
  createCategoryUsingPost,
  deleteCategoryUsingDelete, getArticleCategoriesUsingGet,
  updateCategoryUsingPut
} from "@/api/categoryController.js";

const columns = [
  {
    title: 'ID',
    dataIndex: 'id',
    key: 'id',
    width: 80
  },
  {
    title: '分类代码',
    dataIndex: 'code',
    key: 'code'
  },
  {
    title: '分类名称',
    dataIndex: 'name',
    key: 'name'
  },
  {
    title: '图标',
    dataIndex: 'icon',
    key: 'icon'
  },
  {
    title: '描述',
    dataIndex: 'description',
    key: 'description',
    ellipsis: true
  },
  {
    title: '操作',
    key: 'action',
    width: 200,
    fixed: 'right'
  }
]

const categoriesData = ref([])

const loading = ref(false)
const modalVisible = ref(false)
const modalLoading = ref(false)
const isEdit = ref(false)
const formRef = ref(null)

const formData = reactive({
  id: null,
  code: '',
  name: '',
  icon: '',
  description: '',
  type: 'article',
})

const rules = {
  code: [{ required: true, message: '请输入分类代码', trigger: 'blur' }],
  name: [{ required: true, message: '请输入分类名称', trigger: 'blur' }],
  icon: [{ required: true, message: '请输入图标', trigger: 'blur' }],
  description: [{ required: true, message: '请输入分类描述', trigger: 'blur' }]
}

const showAddModal = () => {
  isEdit.value = false
  formData.id = null
  formData.code = ''
  formData.name = ''
  formData.icon = ''
  formData.description = ''
  modalVisible.value = true
}

const showEditModal = (record) => {
  isEdit.value = true
  formData.id = record.id
  formData.code = record.code
  formData.name = record.name
  formData.icon = record.icon
  formData.description = record.description
  modalVisible.value = true
}

const handleModalOk = async () => {
  try {
    modalLoading.value = true
    if (!isEdit.value) {
      const res = await createCategoryUsingPost(formData)
      if (res.data.code === 0) {
        message.success('类型更新成功')
      } else {
        message.error("类型更新失败")
      }
    } else {
      const res = await updateCategoryUsingPut(formData)
      if (res.data.code === 0) {
        message.success('类型添加成功')
      } else {
        message.error("类型添加失败")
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
    const res = await deleteCategoryUsingDelete({id: id});
    if (res.data.code === 0) {
      message.success('类型删除成功')
    } else if (res.data.code === 50001) {
      message.error(res.data.message);
    } else {
      message.error("类型删除失败");
    }
    await getList();
  } catch (error) {
    message.error('删除失败，请重试')
  } finally {
    loading.value = false
  }
}

const getList = async () => {
  const res = await getArticleCategoriesUsingGet()
  if (res.data.code === 0) {
    categoriesData.value = res.data.data
  } else {
    message.error("获取分类失败")
  }
}

onMounted(() => {
  getList()
})
</script>

<style scoped>
.categories-management {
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
</style>
