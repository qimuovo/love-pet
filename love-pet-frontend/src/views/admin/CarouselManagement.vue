<template>
  <div class="carousel-management">
    <div class="page-header">
      <h2>轮播图管理</h2>
      <a-button type="primary" @click="showAddModal">
        <PlusOutlined /> 添加轮播图
      </a-button>
    </div>

    <a-table
      :columns="columns"
      :data-source="carouselData"
      :pagination="pagination"
      :loading="loading"
      @change="handleTableChange"
      rowKey="id"
    >
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'picture'">
          <img :src="record.picture" :alt="record.title" class="carousel-picture" />
        </template>
        <template v-if="column.key === 'action'">
          <a-space>
            <a-button type="primary" size="small" @click="showEditModal(record)">
              <EditOutlined /> 编辑
            </a-button>
            <a-popconfirm
              title="确定要删除这个轮播图吗？"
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

    <!-- 添加/编辑轮播图模态框 -->
    <a-modal
      :title="isEdit ? '编辑轮播图' : '添加轮播图'"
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
        <a-form-item label="标题" name="title">
          <a-input v-model:value="formData.title" placeholder="请输入轮播图标题" />
        </a-form-item>
        <a-form-item label="描述" name="description">
          <a-textarea v-model:value="formData.description" placeholder="请输入轮播图描述" :rows="3" />
        </a-form-item>
        <a-form-item label="图片" name="picture">
          <a-upload
              :file-list="fileList"
              :before-upload="beforeUpload"
              list-type="picture-card"
              :max-count="1"
              @remove="handleRemove"
              @preview="handlePreview"
          >
            <div v-if="fileList.length < 1">
              <plus-outlined />
              <div style="margin-top: 8px">上传图片</div>
            </div>
          </a-upload>
          <div class="upload-tip">仅支持 JPG、PNG，单张图片最大 5MB</div>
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
  createCarouselUsingPost,
  deleteCarouselUsingDelete,
  getAllCarouselsUsingGet,
  updateCarouselUsingPut
} from "@/api/carouselController.js";
import {testUploadFileUsingPost} from "@/api/fileController.js";

const columns = [
  {
    title: 'ID',
    dataIndex: 'id',
    key: 'id',
    width: 80
  },
  {
    title: '图片',
    dataIndex: 'picture',
    key: 'picture',
    width: 200
  },
  {
    title: '标题',
    dataIndex: 'title',
    key: 'title'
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

const carouselData = ref([])

const pagination = reactive({
  current: 1,
  pageSize: 10,
  total: 0,
  showSizeChanger: true,
  showTotal: (total) => `共 ${total} 条数据`
})

const loading = ref(false)
const modalVisible = ref(false)
const modalLoading = ref(false)
const isEdit = ref(false)
const formRef = ref(null)

const formData = reactive({
  id: null,
  title: '',
  description: '',
  picture: ''
})

const rules = {
  title: [{ required: true, message: '请输入轮播图标题', trigger: 'blur' }],
  description: [{ required: true, message: '请输入轮播图描述', trigger: 'blur' }],
  picture: [{ required: true, message: '请输入图片链接', trigger: 'blur' }]
}

const handleTableChange = (pag) => {
  pagination.current = pag.current
  pagination.pageSize = pag.pageSize
  // 在实际应用中，这里应该调用API获取数据
}

const showAddModal = () => {
  isEdit.value = false
  formData.id = null
  formData.title = ''
  formData.description = ''
  formData.picture = ''
  modalVisible.value = true
}

const showEditModal = (record) => {
  isEdit.value = true
  formData.id = record.id
  formData.title = record.title
  formData.description = record.description
  formData.picture = record.picture
  modalVisible.value = true
}

const handleModalOk = async () => {
  try {
    modalLoading.value = true
    if (isEdit.value) {
      // 编辑现有轮播图
      const res = await updateCarouselUsingPut(formData);
      if (res.data.code === 0) {
        message.success("更新成功");
        await getList();
      } else {
        message.error("更新失败")
      }
    } else {
      // 添加新轮播图
      const res = await createCarouselUsingPost(formData);
      if (res.data.code === 0) {
        message.success("添加成功");
        await getList();
      } else {
        message.error("添加失败")
      }
    }
    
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
    const res = await deleteCarouselUsingDelete({ id: id });
    if (res.data.code === 0) {
      message.success("轮播图删除成功");
      await getList();
    } else {
      message.error("删除失败")
    }
  } catch (error) {
    message.error('删除失败，请重试')
  } finally {
    loading.value = false
  }
}

const getList = async () => {
  const res = await getAllCarouselsUsingGet();
  if (res.data.code === 0) {
    carouselData.value = res.data.data.records;
    pagination.total = res.data.data.total;
  } else {
    message.error(res.data.message)
  }
}

onMounted(() => {
  getList();
})

const fileList = ref([])

const beforeUpload = async (file) => {
  const isImage = file.type.startsWith('image/')
  if (!isImage) {
    message.error('只能上传图片文件!')
    return false
  }

  const isLt5M = file.size / 1024 / 1024 < 5
  if (!isLt5M) {
    message.error('图片大小不能超过 5MB!')
    return false
  }

  try {
    const res = await testUploadFileUsingPost({}, file)
    if (res.data.code === 0 && res.data.data) {
      const imageUrl = res.data.data

      // 设置 formData.picture
      formData.picture = imageUrl

      // 设置文件列表（显示图片预览）
      fileList.value = [{
        uid: file.uid,
        name: file.name,
        status: 'done',
        url: imageUrl
      }]

      message.success('上传成功')
    } else {
      message.error('上传失败: ' + (res.data.message || '未知错误'))
    }
  } catch (e) {
    message.error('上传异常')
    console.error(e)
  }

  return false // 阻止自动上传
}

const handleRemove = () => {
  fileList.value = []
  formData.picture = ''
}

const previewImageUrl = ref('')
const previewVisible = ref(false)

const handlePreview = (file) => {
  previewImageUrl.value = file.url || file.thumbUrl
  window.open(previewImageUrl.value, '_blank')
}

</script>

<style scoped>
.carousel-management {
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

.carousel-picture {
  width: 180px;
  height: 100px;
  object-fit: cover;
  border-radius: 4px;
}

.picture-preview {
  margin-top: 8px;
}

.picture-preview img {
  max-width: 100%;
  max-height: 200px;
  border-radius: 4px;
}
</style>
