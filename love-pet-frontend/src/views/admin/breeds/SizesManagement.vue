<template>
  <div class="sizes-management">
    <div class="page-header">
      <h2>体型管理</h2>
      <a-button type="primary" @click="showAddModal">
        <PlusOutlined /> 添加体型
      </a-button>
    </div>

    <a-table
        :columns="columns"
        :data-source="sizesData"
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
                title="确定要删除这个体型吗？"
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

    <!-- 添加/编辑体型模态框 -->
    <a-modal
        :title="isEdit ? '编辑体型' : '添加体型'"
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
        <a-form-item label="体型代码" name="code">
          <a-input v-model:value="formData.code" placeholder="请输入体型代码，如small、medium、large" />
        </a-form-item>
        <a-form-item label="体型名称" name="name">
          <a-input v-model:value="formData.name" placeholder="请输入体型名称，如小型、中型、大型" />
        </a-form-item>
        <a-form-item label="描述" name="description">
          <a-textarea v-model:value="formData.description" placeholder="请输入体型描述" :rows="3" />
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
  deleteCategoryUsingDelete,
  getSizeCategoriesUsingGet,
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
    title: '体型代码',
    dataIndex: 'code',
    key: 'code'
  },
  {
    title: '体型名称',
    dataIndex: 'name',
    key: 'name'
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

const sizesData = ref([])

const loading = ref(false)
const modalVisible = ref(false)
const modalLoading = ref(false)
const isEdit = ref(false)
const formRef = ref(null)

const formData = reactive({
  id: null,
  code: '',
  name: '',
  description: '',
  type: 'size',
})

const rules = {
  code: [{ required: true, message: '请输入体型代码', trigger: 'blur' }],
  name: [{ required: true, message: '请输入体型名称', trigger: 'blur' }],
  description: [{ required: true, message: '请输入体型描述', trigger: 'blur' }]
}

const showAddModal = () => {
  isEdit.value = false
  formData.id = null
  formData.code = ''
  formData.name = ''
  formData.description = ''
  modalVisible.value = true
}

const showEditModal = (record) => {
  isEdit.value = true
  formData.id = record.id
  formData.code = record.code
  formData.name = record.name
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
  const res = await getSizeCategoriesUsingGet()
  if (res.data.code === 0) {
    sizesData.value = res.data.data
  } else {
    message.error("获取分类失败")
  }
}

onMounted(() => {
  getList()
})
</script>

<style scoped>
.sizes-management {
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
