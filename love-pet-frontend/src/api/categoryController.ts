// @ts-ignore
/* eslint-disable */
import request from "@/request";

/** updateCategory PUT /api/category */
export async function updateCategoryUsingPut(
  body: API.Category,
  options?: { [key: string]: any }
) {
  return request<API.BaseResponseBoolean_>("/api/category", {
    method: "PUT",
    headers: {
      "Content-Type": "application/json",
    },
    data: body,
    ...(options || {}),
  });
}

/** createCategory POST /api/category */
export async function createCategoryUsingPost(
  body: API.Category,
  options?: { [key: string]: any }
) {
  return request<API.BaseResponseBoolean_>("/api/category", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    data: body,
    ...(options || {}),
  });
}

/** deleteCategory DELETE /api/category/${param0} */
export async function deleteCategoryUsingDelete(
  // 叠加生成的Param类型 (非body参数swagger默认没有生成对象)
  params: API.deleteCategoryUsingDELETEParams,
  options?: { [key: string]: any }
) {
  const { id: param0, ...queryParams } = params;
  return request<API.BaseResponseBoolean_>(`/api/category/${param0}`, {
    method: "DELETE",
    params: { ...queryParams },
    ...(options || {}),
  });
}

/** getArticleCategories GET /api/category/article */
export async function getArticleCategoriesUsingGet(options?: {
  [key: string]: any;
}) {
  return request<API.BaseResponseListCategory_>("/api/category/article", {
    method: "GET",
    ...(options || {}),
  });
}

/** getPetCategories GET /api/category/pet */
export async function getPetCategoriesUsingGet(options?: {
  [key: string]: any;
}) {
  return request<API.BaseResponseListCategory_>("/api/category/pet", {
    method: "GET",
    ...(options || {}),
  });
}

/** getPostCategories GET /api/category/post */
export async function getPostCategoriesUsingGet(options?: {
  [key: string]: any;
}) {
  return request<API.BaseResponseListCategory_>("/api/category/post", {
    method: "GET",
    ...(options || {}),
  });
}

/** getSizeCategories GET /api/category/size */
export async function getSizeCategoriesUsingGet(options?: {
  [key: string]: any;
}) {
  return request<API.BaseResponseListCategory_>("/api/category/size", {
    method: "GET",
    ...(options || {}),
  });
}
