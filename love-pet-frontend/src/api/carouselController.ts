// @ts-ignore
/* eslint-disable */
import request from "@/request";

/** getAllCarousels GET /api/carousel */
export async function getAllCarouselsUsingGet(options?: {
  [key: string]: any;
}) {
  return request<API.BaseResponsePageCarousel_>("/api/carousel", {
    method: "GET",
    ...(options || {}),
  });
}

/** updateCarousel PUT /api/carousel */
export async function updateCarouselUsingPut(
  body: API.Carousel,
  options?: { [key: string]: any }
) {
  return request<API.BaseResponseBoolean_>("/api/carousel", {
    method: "PUT",
    headers: {
      "Content-Type": "application/json",
    },
    data: body,
    ...(options || {}),
  });
}

/** createCarousel POST /api/carousel */
export async function createCarouselUsingPost(
  body: API.Carousel,
  options?: { [key: string]: any }
) {
  return request<API.BaseResponseBoolean_>("/api/carousel", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    data: body,
    ...(options || {}),
  });
}

/** getCarouselById GET /api/carousel/${param0} */
export async function getCarouselByIdUsingGet(
  // 叠加生成的Param类型 (非body参数swagger默认没有生成对象)
  params: API.getCarouselByIdUsingGETParams,
  options?: { [key: string]: any }
) {
  const { id: param0, ...queryParams } = params;
  return request<API.BaseResponseCarousel_>(`/api/carousel/${param0}`, {
    method: "GET",
    params: { ...queryParams },
    ...(options || {}),
  });
}

/** deleteCarousel DELETE /api/carousel/${param0} */
export async function deleteCarouselUsingDelete(
  // 叠加生成的Param类型 (非body参数swagger默认没有生成对象)
  params: API.deleteCarouselUsingDELETEParams,
  options?: { [key: string]: any }
) {
  const { id: param0, ...queryParams } = params;
  return request<API.BaseResponseBoolean_>(`/api/carousel/${param0}`, {
    method: "DELETE",
    params: { ...queryParams },
    ...(options || {}),
  });
}
