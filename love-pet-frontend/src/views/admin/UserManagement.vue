<template>
  <div class="user-management">
    <div class="page-header">
      <h2>用户管理</h2>
      <div class="search-box">
        <a-input-search
          v-model:value="searchKeyword"
          placeholder="搜索用户名/邮箱"
          style="width: 300px"
          @search="handleSearch"
        />
      </div>
    </div>

    <a-table
      :columns="columns"
      :data-source="userData"
      :pagination="pagination"
      :loading="loading"
      @change="handleTableChange"
      rowKey="id"
    >
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'avatar'">
          <a-avatar :src="record.avatar">
            {{ record.avatar }}
          </a-avatar>
        </template>
        <template v-if="column.key === 'status'">
          <a-tag :color="record.status === 'active' ? 'green' : 'red'">
            {{ record.status }}
          </a-tag>
        </template>
        <template v-if="column.key === 'action'">
          <a-space>
            <a-button type="primary" size="small" @click="showEditModal(record)">
              <EditOutlined /> 编辑
            </a-button>
            <a-button 
              type="primary" 
              :danger="record.status === 'active'"
              size="small"
              @click="toggleUserStatus(record)"
            >
              {{ record.status === 'active' ? '封禁' : '解封' }}
            </a-button>
          </a-space>
        </template>
      </template>
    </a-table>

    <!-- 编辑用户模态框 -->
    <a-modal
      title="编辑用户信息"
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
        <a-form-item label="用户名" name="userName">
          <a-input v-model:value="formData.userName" placeholder="请输入用户名" />
        </a-form-item>
        <a-form-item label="邮箱" name="email">
          <a-input v-model:value="formData.email" placeholder="请输入邮箱" />
        </a-form-item>
        <a-form-item label="手机号" name="phone">
          <a-input v-model:value="formData.phone" placeholder="请输入手机号" />
        </a-form-item>
        <a-form-item label="状态" name="status">
          <a-select v-model:value="formData.status">
            <a-select-option value="active">正常</a-select-option>
            <a-select-option value="forbidden">封禁</a-select-option>
          </a-select>
        </a-form-item>
      </a-form>
    </a-modal>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { message } from 'ant-design-vue'
import { EditOutlined } from '@ant-design/icons-vue'
import {listUserVoByPageUsingGet, updateUserUsingPut} from "@/api/userController.js";

const columns = [
  {
    title: 'ID',
    dataIndex: 'id',
    key: 'id',
    width: 80
  },
  {
    title: '头像',
    dataIndex: 'avatar',
    key: 'avatar',
    width: 80
  },
  {
    title: '用户名',
    dataIndex: 'userName',
    key: 'userName'
  },
  {
    title: '邮箱',
    dataIndex: 'email',
    key: 'email'
  },
  {
    title: '手机号',
    dataIndex: 'phone',
    key: 'phone'
  },
  {
    title: '注册时间',
    dataIndex: 'createTime',
    key: 'createTime'
  },
  {
    title: '状态',
    dataIndex: 'status',
    key: 'status',
    width: 100
  },
  {
    title: '操作',
    key: 'action',
    width: 180,
    fixed: 'right'
  }
]

/*const userData = ref([
  {
    id: 1,
    username: '猫咪爱好者',
    email: 'cat@example.com',
    phone: '13800138001',
    avatar: '/placeholder.svg?height=32&width=32',
    registerTime: '2024-01-15',
    status: 'active'
  },
  {
    id: 2,
    username: '狗狗训练师',
    email: 'dog@example.com',
    phone: '13800138002',
    avatar: '/placeholder.svg?height=32&width=32',
    registerTime: '2024-01-14',
    status: 'active'
  },
  {
    id: 3,
    username: '新手铲屎官',
    email: 'newbie@example.com',
    phone: '13800138003',
    avatar: '/placeholder.svg?height=32&width=32',
    registerTime: '2024-01-13',
    status: 'active'
  },
  {
    id: 4,
    username: '宠物健康达人',
    email: 'health@example.com',
    phone: '13800138004',
    avatar: '/placeholder.svg?height=32&width=32',
    registerTime: '2024-01-12',
    status: 'forbidden'
  },
  {
    id: 5,
    username: '猫咪美食家',
    email: 'food@example.com',
    phone: '13800138005',
    avatar: '/placeholder.svg?height=32&width=32',
    registerTime: '2024-01-11',
    status: 'active'
  }
])*/
const userData = ref([]);
const allUserData = ref([]) // 保存全部数据

const pagination = reactive({
  current: 1,
  pageSize: 10,
  total: 5,
  showSizeChanger: true,
  showTotal: (total) => `共 ${total} 条数据`
})

const loading = ref(false)
const searchKeyword = ref('')
const modalVisible = ref(false)
const modalLoading = ref(false)
const formRef = ref(null)

const formData = reactive({
  id: null,
  userName: '',
  email: '',
  phone: '',
  status: 'active'
})

const rules = {
  userName: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入有效的邮箱地址', trigger: 'blur' }
  ],
  phone: [{ required: true, message: '请输入手机号', trigger: 'blur' }],
  status: [{ required: true, message: '请选择状态', trigger: 'change' }]
}

const handleTableChange = (pag) => {
  pagination.current = pag.current
  pagination.pageSize = pag.pageSize

  const keyword = searchKeyword.value.trim().toLowerCase()
  const base = keyword
      ? allUserData.value.filter(user =>
          user.userName.toLowerCase().includes(keyword) ||
          user.email.toLowerCase().includes(keyword)
      )
      : allUserData.value

  pagination.total = base.length
  const start = (pagination.current - 1) * pagination.pageSize
  const end = start + pagination.pageSize
  userData.value = base.slice(start, end)
}


const handleSearch = () => {
  loading.value = true

  // 转小写后比较，防止大小写不一致
  const keyword = searchKeyword.value.trim().toLowerCase()

  const filtered = allUserData.value.filter(user => {
    return (
        user.userName.toLowerCase().includes(keyword) ||
        user.email.toLowerCase().includes(keyword)
    )
  })

  // 重新分页（默认展示第一页）
  pagination.current = 1
  pagination.total = filtered.length
  userData.value = filtered.slice(0, pagination.pageSize)

  loading.value = false
}


const showEditModal = (record) => {
  formData.id = record.id
  formData.userName = record.userName
  formData.email = record.email
  formData.phone = record.phone
  formData.status = record.status
  modalVisible.value = true
}

const handleModalOk = async () => {
  try {
    modalLoading.value = true
    const res = await updateUserUsingPut(formData);
    if (res.data.code === 0) {
      message.success('用户信息更新成功')
    } else {
      message.error(res.data.message)
    }
    await getList()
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

const toggleUserStatus = async (record) => {
  loading.value = true
  const updateRequest = {
    id: record.id,
    status: record.status === 'forbidden' ? 'active' : 'forbidden'
  }
  try {
    modalLoading.value = true
    const res = await updateUserUsingPut(updateRequest);
    if (res.data.code === 0) {
      message.success('更新成功')
    } else {
      message.error(res.data.message)
    }
    await getList()
    loading.value = false
  } catch (error) {
    message.error('操作失败，请重试')
  } finally {
    loading.value = false
  }
}

const getList = async () => {
  const pageRequest = {
    current: 1,
    pageSize: 10,
  }
  const res = await listUserVoByPageUsingGet(pageRequest);
  if (res.data.code === 0) {
    allUserData.value = res.data.data.records;
    userData.value = allUserData.value.slice(0, pagination.pageSize); // 默认第一页
    pagination.total = res.data.data.total || allUserData.value.length;
  } else {
    message.error(res.data.message)
  }
}

onMounted(() => {
  getList();
})
</script>

<style scoped>
.user-management {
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
