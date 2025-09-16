import { createRouter, createWebHistory } from "vue-router"
import BasicLayout from "@/layout/BasicLayout.vue"
import AdminLayout from "@/layout/AdminLayout.vue"

const routes = [
  {
    path: "/",
    component: BasicLayout,
    children: [
      {
        path: "",
        name: "Home",
        component: () => import("@/views/HomePage.vue"),
        meta: { title: "首页" },
      },
      {
        path: "/pet-showcase",
        name: "PetShow",
        component: () => import("@/views/PetShowcasePage.vue"),
        meta: { title: "萌宠展示" },
      },
      {
        path: "/breeds",
        name: "Breeds",
        component: () => import("@/views/BreedsPage.vue"),
        meta: { title: "品种百科" },
      },
      {
        path: "/health",
        name: "Health",
        component: () => import("@/views/HealthPage.vue"),
        meta: { title: "健康护理" },
      },
      {
        path: "/diet",
        name: "Diet",
        component: () => import("@/views/DietPage.vue"),
        meta: { title: "饮食指南" },
      },
      {
        path: "/training",
        name: "Training",
        component: () => import("@/views/TrainingPage.vue"),
        meta: { title: "行为训练" },
      },
      {
        path: "/care-tips",
        name: "CareTips",
        component: () => import("@/views/CareTipsPage.vue"),
        meta: { title: "养护技巧" },
      },
      {
        path: "/community",
        name: "Community",
        component: () => import("@/views/CommunityPage.vue"),
        meta: { title: "帖子交流" },
      },
      {
        path: "/my_space",
        name: "MySpace",
        component: () => import("@/views/MySpacePage.vue"),
        meta: { title: "我的空间" },
      },
    ],
  },
  {
    path: "/user/login",
    name: "Login",
    component: () => import("@/views/LoginPage.vue"),
    meta: { title: "用户登录" },
  },
  {
    path: "/user/register",
    name: "Register",
    component: () => import("@/views/RegisterPage.vue"),
    meta: { title: "用户注册" },
  },
  // 后台管理路由
  {
    path: "/admin",
    component: AdminLayout,
    meta: { requiresAuth: true },
    children: [
      {
        path: "dashboard",
        name: "AdminDashboard",
        component: () => import("@/views/admin/Dashboard.vue"),
        meta: { title: "控制台" },
      },
      {
        path: "carousel",
        name: "CarouselManagement",
        component: () => import("@/views/admin/CarouselManagement.vue"),
        meta: { title: "轮播图管理" },
      },
      {
        path: "users",
        name: "UserManagement",
        component: () => import("@/views/admin/UserManagement.vue"),
        meta: { title: "用户管理" },
      },
      {
        path: "breeds/types",
        name: "TypesManagement",
        component: () => import("@/views/admin/breeds/TypesManagement.vue"),
        meta: { title: "宠物类型管理" },
      },
      {
        path: "breeds/sizes",
        name: "SizesManagement",
        component: () => import("@/views/admin/breeds/SizesManagement.vue"),
        meta: { title: "体型管理" },
      },
      {
        path: "breeds/list",
        name: "BreedsManagement",
        component: () => import("@/views/admin/breeds/BreedsManagement.vue"),
        meta: { title: "品种管理" },
      },
      {
        path: "health/categories",
        name: "HealthCategoriesManagement",
        component: () => import("@/views/admin/health/CategoriesManagement.vue"),
        meta: { title: "健康分类管理" },
      },
      {
        path: "health/articles",
        name: "HealthArticlesManagement",
        component: () => import("@/views/admin/health/ArticlesManagement.vue"),
        meta: { title: "健康文章管理" },
      },
      {
        path: "community/categories",
        name: "CommunityCategoriesManagement",
        component: () => import("@/views/admin/community/CategoriesManagement.vue"),
        meta: { title: "社区分类管理" },
      },
      {
        path: "community/posts",
        name: "CommunityPostsManagement",
        component: () => import("@/views/admin/community/PostsManagement.vue"),
        meta: { title: "帖子管理" },
      },
      {
        path: "pets",
        name: "PetsManagement",
        component: () => import("@/views/admin/PetsManagement.vue"),
        meta: { title: "萌宠管理" },
      },
    ],
  },
  {
    path: "/:pathMatch(.*)*",
    name: "NotFound",
    component: () => import("@/views/NotFoundPage.vue"),
    meta: { title: "页面未找到" },
  },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

// 路由守卫 - 设置页面标题
router.beforeEach((to, from, next) => {
  if (to.meta.title) {
    document.title = `${to.meta.title} - 萌趣养`
  }

  /*// 检查后台管理权限
  if (to.meta.requiresAuth) {
    const adminToken = localStorage.getItem("adminToken")
    if (!adminToken) {
      next("/user/login")
      return
    }
  }*/

  next()
})

export default router