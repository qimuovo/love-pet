<template>
  <div class="admin-dashboard">
    <a-row :gutter="16">
      <a-col :span="6" v-for="card in statCards" :key="card.title">
        <a-card class="stat-card">
          <div class="stat-icon" :style="{ backgroundColor: card.color }">
            <component :is="card.icon" />
          </div>
          <div class="stat-info">
            <div class="stat-title">{{ card.title }}</div>
            <div class="stat-value">{{ card.value }}</div>
          </div>
        </a-card>
      </a-col>
    </a-row>

    <a-row :gutter="16" style="margin-top: 24px">
      <a-col :span="12">
        <a-card title="最近发布的帖子" :bordered="false">
          <a-list
            :data-source="recentPosts"
            :pagination="false"
            size="small"
          >
            <template #renderItem="{ item }">
              <a-list-item>
                <a-list-item-meta>
                  <template #title>{{ item.title }}</template>
                  <template #description>
                    <span>{{ item.author }} · {{ item.time }}</span>
                  </template>
                </a-list-item-meta>
                <template #extra>
                  <a-tag :color="getStatusColor(item.status)">{{ item.status }}</a-tag>
                </template>
              </a-list-item>
            </template>
          </a-list>
        </a-card>
      </a-col>
      <a-col :span="12">
        <a-card title="最近注册的用户" :bordered="false">
          <a-list
            :data-source="recentUsers"
            :pagination="false"
            size="small"
          >
            <template #renderItem="{ item }">
              <a-list-item>
                <a-list-item-meta>
                  <template #avatar>
                    <a-avatar :src="item.avatar">{{ item.username.charAt(0) }}</a-avatar>
                  </template>
                  <template #title>{{ item.username }}</template>
                  <template #description>
                    <span>注册时间: {{ item.registerTime }}</span>
                  </template>
                </a-list-item-meta>
                <template #extra>
                  <a-tag :color="item.status === '正常' ? 'green' : 'red'">{{ item.status }}</a-tag>
                </template>
              </a-list-item>
            </template>
          </a-list>
        </a-card>
      </a-col>
    </a-row>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import {
  UserOutlined,
  FileTextOutlined,
  HeartOutlined,
  CommentOutlined,
  CheckCircleOutlined,
  ExclamationCircleOutlined,
  InfoCircleOutlined,
  AppstoreOutlined
} from '@ant-design/icons-vue'

const statCards = ref([
  {
    title: '用户总数',
    value: '1,234',
    icon: UserOutlined,
    color: '#1890ff'
  },
  {
    title: '品种总数',
    value: '56',
    icon: AppstoreOutlined,
    color: '#52c41a'
  },
  {
    title: '帖子总数',
    value: '3,456',
    icon: FileTextOutlined,
    color: '#722ed1'
  },
  {
    title: '萌宠总数',
    value: '789',
    icon: HeartOutlined,
    color: '#fa8c16'
  }
])

const recentPosts = ref([
  {
    id: 1,
    title: '我家猫咪最近不爱吃饭怎么办？',
    author: '猫咪爱好者',
    time: '2小时前',
    status: '已审核'
  },
  {
    id: 2,
    title: '分享一下狗狗训练的经验',
    author: '狗狗训练师',
    time: '3小时前',
    status: '已审核'
  },
  {
    id: 3,
    title: '新手养宠需要准备什么？',
    author: '新手铲屎官',
    time: '5小时前',
    status: '待审核'
  },
  {
    id: 4,
    title: '宠物医院推荐',
    author: '宠物健康达人',
    time: '1天前',
    status: '已审核'
  },
  {
    id: 5,
    title: '这个猫粮怎么样？',
    author: '猫咪美食家',
    time: '1天前',
    status: '已拒绝'
  }
])

const recentUsers = ref([
  {
    id: 1,
    username: '猫咪爱好者',
    avatar: '/placeholder.svg?height=32&width=32',
    registerTime: '2024-01-15',
    status: '正常'
  },
  {
    id: 2,
    username: '狗狗训练师',
    avatar: '/placeholder.svg?height=32&width=32',
    registerTime: '2024-01-14',
    status: '正常'
  },
  {
    id: 3,
    username: '新手铲屎官',
    avatar: '/placeholder.svg?height=32&width=32',
    registerTime: '2024-01-13',
    status: '正常'
  },
  {
    id: 4,
    username: '宠物健康达人',
    avatar: '/placeholder.svg?height=32&width=32',
    registerTime: '2024-01-12',
    status: '封禁'
  },
  {
    id: 5,
    username: '猫咪美食家',
    avatar: '/placeholder.svg?height=32&width=32',
    registerTime: '2024-01-11',
    status: '正常'
  }
])

const systemNotices = ref([
  {
    id: 1,
    title: '系统更新通知',
    description: '系统将于今晚22:00-23:00进行例行维护，请提前做好准备。',
    time: '2024-01-15 10:00',
    icon: InfoCircleOutlined,
    color: 'blue'
  },
  {
    id: 2,
    title: '新功能上线',
    description: '萌宠展示功能已上线，用户可以上传自己的宠物照片了。',
    time: '2024-01-14 14:30',
    icon: CheckCircleOutlined,
    color: 'green'
  },
  {
    id: 3,
    title: '安全警告',
    description: '检测到异常登录行为，请及时检查系统安全。',
    time: '2024-01-13 09:15',
    icon: ExclamationCircleOutlined,
    color: 'red'
  }
])

const getStatusColor = (status) => {
  switch (status) {
    case '已审核':
      return 'green'
    case '待审核':
      return 'orange'
    case '已拒绝':
      return 'red'
    default:
      return 'default'
  }
}
</script>

<style scoped>
.admin-dashboard {
  padding: 0;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: 20px;
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 16px;
  color: white;
  font-size: 24px;
}

.stat-info {
  flex: 1;
}

.stat-title {
  color: rgba(0, 0, 0, 0.45);
  font-size: 14px;
  margin-bottom: 4px;
}

.stat-value {
  color: rgba(0, 0, 0, 0.85);
  font-size: 24px;
  font-weight: bold;
}

.notice-content {
  margin-bottom: 16px;
}

.notice-title {
  font-weight: bold;
  margin-bottom: 4px;
}

.notice-time {
  font-size: 12px;
  color: rgba(0, 0, 0, 0.45);
  margin-bottom: 8px;
}

.notice-description {
  color: rgba(0, 0, 0, 0.65);
}
</style>
