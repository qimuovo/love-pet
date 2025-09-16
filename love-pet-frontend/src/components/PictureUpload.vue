<template>
  <div class="picture-upload">
    <a-upload
        list-type="picture-card"
        :show-upload-list="false"
        :custom-request="handleUpload"
        :before-upload="beforeUpload"
    >
      <img v-if="picture?.url" :src="picture?.url" alt="avatar" />
      <div v-else>
        <loading-outlined v-if="loading"></loading-outlined>
        <plus-outlined v-else></plus-outlined>
        <div class="ant-upload-text">点击或拖拽上传图片</div>
      </div>
    </a-upload>
  </div>
</template>
<script lang="ts" setup>
import { ref } from 'vue';
import { PlusOutlined, LoadingOutlined } from '@ant-design/icons-vue';
import { message } from 'ant-design-vue';
import type { UploadProps } from 'ant-design-vue';
// import { uploadPictureUsingPost } from '@/api/pictureController.ts'

const loading = ref<boolean>(false);

// 接收父组件传递的参数
interface Props {
  picture?: API.PictureVO
  spaceId?: number
  onSuccess?: (newPicture: API.PictureVO) => void
}
const  props = defineProps<Props>();


/**
 * 上传前的校验
 * @param file
 */
const beforeUpload = (file: UploadProps['fileList'][number]) => {
  // 校验图片格式
  const isJpgOrPng = file.type === 'image/jpeg' || file.type === 'image/jpg' || file.type === 'image/png';
  if (!isJpgOrPng) {
    message.error('图片类型不符');
  }
  // 校验图片大小
  const isLt5M = file.size / 1024 / 1024 < 5;
  if (!isLt5M) {
    message.error('图片太大');
  }
  return isJpgOrPng && isLt5M;
};

/**
 * 上传图片到后端
 */
const handleUpload = async ( {file} ) => {
  loading.value = true
  try {
    const params: API.PictureUploadRequest = props.picture ? {id: props.picture.id} : {}
    params.spaceId = props.spaceId
    // const res = await uploadPictureUsingPost(params, {}, file);
    if (res.data.code === 0 && res.data.data) {
      message.success("图片上传成功")
      // 将上传成功的图片传递给父组件
      props.onSuccess?.(res.data.data)
    } else {
      message.error("图片上传失败，" + res.data.message)
    }
  } catch (e) {
    console.log("图片上传失败, ", e)
    message.error("图片上传失败，" + e.message)
  }
  loading.value = false
}

</script>
<style scoped>
.picture-upload :deep(.ant-upload) {
  width: 100% !important;
  height: 100% !important;
  min-width: 152px;
  min-height: 152px;
}

.picture-upload img {
  max-width: 100%;
  max-height: 480px;
}

.ant-upload-select-picture-card i {
  font-size: 32px;
  color: #999;
}

.ant-upload-select-picture-card .ant-upload-text {
  margin-top: 8px;
  color: #666;
}
</style>