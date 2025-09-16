import { defineStore } from "pinia";
import { ref } from "vue";
import {getLoginUserUsingGet} from "@/api/userController.js";
// import { getLoginUserUsingGet } from '@/api/userController.ts'

/**
 * 存储登录用户信息的状态
 */
// 一个状态就存储一类要共享的数据
export const useLoginUserStore = defineStore("loginUser", () => {
  // 定义状态的初始值
  const loginUser = ref({
    id: 0,
    userAccount: '',
    userName: "未登录",
    avatar: '',
  });

  // 定义更改状态的方法
  async function fetchLoginUser() {
    const res = await getLoginUserUsingGet();
    if (res.data.code === 0 && res.data.data) {
      loginUser.value = res.data.data;
    }
  }

  function setLoginUser(newLoginUser) {
    loginUser.value = newLoginUser;
  }

  return { loginUser, setLoginUser, fetchLoginUser };
});
