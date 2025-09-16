// @ts-ignore
/* eslint-disable */
import request from "@/request";

/** updateBreed PUT /api/breed */
export async function updateBreedUsingPut(
  body: API.BreedDTO,
  options?: { [key: string]: any }
) {
  return request<API.BaseResponseBoolean_>("/api/breed", {
    method: "PUT",
    headers: {
      "Content-Type": "application/json",
    },
    data: body,
    ...(options || {}),
  });
}

/** createBreed POST /api/breed */
export async function createBreedUsingPost(
  body: API.BreedDTO,
  options?: { [key: string]: any }
) {
  return request<API.BaseResponseBoolean_>("/api/breed", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    data: body,
    ...(options || {}),
  });
}

/** deleteBreed DELETE /api/breed/${param0} */
export async function deleteBreedUsingDelete(
  // 叠加生成的Param类型 (非body参数swagger默认没有生成对象)
  params: API.deleteBreedUsingDELETEParams,
  options?: { [key: string]: any }
) {
  const { id: param0, ...queryParams } = params;
  return request<API.BaseResponseBoolean_>(`/api/breed/${param0}`, {
    method: "DELETE",
    params: { ...queryParams },
    ...(options || {}),
  });
}

/** getAllBreeds GET /api/breed/page */
export async function getAllBreedsUsingGet(options?: { [key: string]: any }) {
  return request<API.BaseResponsePageBreedVO_>("/api/breed/page", {
    method: "GET",
    ...(options || {}),
  });
}
