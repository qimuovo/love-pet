// @ts-ignore
/* eslint-disable */
import request from '@/request'

/** 添加宠物 POST /api/pet/add */
export async function addPetUsingPost(body: API.PetAddRequest, options?: { [key: string]: any }) {
  return request<API.BaseResponseLong>('/api/pet/add', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    data: body,
    ...(options || {}),
  })
}

/** 删除宠物 POST /api/pet/delete */
export async function deletePetUsingPost(body: API.DeleteRequest, options?: { [key: string]: any }) {
  return request<API.BaseResponseBoolean>('/api/pet/delete', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    data: body,
    ...(options || {}),
  })
}

/** 管理员删除宠物 POST /api/pet/delete/admin */
export async function deletePetAdminUsingPost(body: API.DeleteRequest, options?: { [key: string]: any }) {
  return request<API.BaseResponseBoolean>('/api/pet/delete/admin', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    data: body,
    ...(options || {}),
  })
}

/** 根据 id 获取宠物（封装类） GET /api/pet/get/vo */
export async function getPetVOByIdUsingGet(
  params: {
    // query
    /** id */
    id: number
  },
  options?: { [key: string]: any },
) {
  return request<API.BaseResponsePetVO>('/api/pet/get/vo', {
    method: 'GET',
    params: {
      ...params,
    },
    ...(options || {}),
  })
}

/** 分页获取宠物列表（仅展示已审核的） POST /api/pet/list/page/vo */
export async function listPetVOByPageUsingPost(body: API.PetQueryRequest, options?: { [key: string]: any }) {
  return request<API.BaseResponsePagePetVO>('/api/pet/list/page/vo', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    data: body,
    ...(options || {}),
  })
}

/** 分页获取宠物列表（管理员） POST /api/pet/list/page/vo/admin */
export async function listPetVOByPageAdminUsingPost(body: API.PetQueryRequest, options?: { [key: string]: any }) {
  return request<API.BaseResponsePagePetVO>('/api/pet/list/page/vo/admin', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    data: body,
    ...(options || {}),
  })
}

/** 分页获取当前用户创建的宠物列表 POST /api/pet/my/list/page/vo */
export async function listMyPetVOByPageUsingPost(body: API.PetQueryRequest, options?: { [key: string]: any }) {
  return request<API.BaseResponsePagePetVO>('/api/pet/my/list/page/vo', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    data: body,
    ...(options || {}),
  })
}

/** 审核宠物 POST /api/pet/review */
export async function reviewPetUsingPost(body: API.PetReviewRequest, options?: { [key: string]: any }) {
  return request<API.BaseResponseBoolean>('/api/pet/review', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    data: body,
    ...(options || {}),
  })
}

/** 更新宠物（仅本人） POST /api/pet/update */
export async function updatePetUsingPost(body: API.PetUpdateRequest, options?: { [key: string]: any }) {
  return request<API.BaseResponseBoolean>('/api/pet/update', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    data: body,
    ...(options || {}),
  })
}