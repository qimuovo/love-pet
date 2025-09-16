package com.pet.lovepet.controller;

import com.pet.lovepet.common.BaseResponse;
import com.pet.lovepet.common.ResultUtils;
import com.pet.lovepet.exception.BusinessException;
import com.pet.lovepet.exception.ErrorCode;
import com.pet.lovepet.manager.LocalFileManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

@RestController
@RequestMapping("/file")
@Slf4j
public class FileController {

    @Resource
    private LocalFileManager localFileManager;

    @Value("${file.upload.path:uploads}")
    private String uploadPath;

    @PostConstruct
    public void init() {
        // 初始化时创建上传目录
        localFileManager.createUploadDirectory();
    }

    /**
     * 测试文件上传
     */
    @PostMapping("/test/upload")
    public BaseResponse<String> testUploadFile(@RequestPart("file") MultipartFile multipartFile, HttpServletRequest request) {
        if (multipartFile.isEmpty()) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "文件不能为空");
        }

        // 获取原始文件名
        String originalFilename = multipartFile.getOriginalFilename();
        if (originalFilename == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "文件名不能为空");
        }

        // 验证文件类型
        String fileExtension = getFileExtension(originalFilename);
        if (!isValidImageFile(fileExtension)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "只支持图片文件上传");
        }

        File tempFile = null;
        try {
            // 创建临时文件
            tempFile = File.createTempFile("upload_", "." + fileExtension);
            multipartFile.transferTo(tempFile);

            // 使用LocalFileManager保存文件
            String relativePath = localFileManager.saveFile(tempFile, "test");

            // 构建访问URL
            String baseUrl = getBaseUrl(request);
            String accessUrl = baseUrl + "/file/image/" + relativePath;
            
            log.info("文件上传成功: {}", accessUrl);
            return ResultUtils.success(accessUrl);
            
        } catch (IOException e) {
            log.error("文件上传失败", e);
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "文件上传失败");
        } finally {
            // 清理临时文件
            if (tempFile != null && tempFile.exists()) {
                boolean deleted = tempFile.delete();
                if (!deleted) {
                    log.warn("临时文件删除失败: {}", tempFile.getAbsolutePath());
                }
            }
        }
    }

    /**
     * 获取文件扩展名
     */
    private String getFileExtension(String filename) {
        int lastDotIndex = filename.lastIndexOf(".");
        if (lastDotIndex == -1) {
            return "";
        }
        return filename.substring(lastDotIndex + 1).toLowerCase();
    }

    /**
     * 验证是否为有效的图片文件
     */
    private boolean isValidImageFile(String extension) {
        String[] validExtensions = {"jpg", "jpeg", "png", "gif", "bmp", "webp"};
        for (String validExt : validExtensions) {
            if (validExt.equals(extension)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 获取基础URL
     */
    private String getBaseUrl(HttpServletRequest request) {
        String scheme = request.getScheme();
        String serverName = request.getServerName();
        int port = request.getServerPort();
        String contextPath = request.getContextPath();
        
        StringBuilder baseUrl = new StringBuilder();
        baseUrl.append(scheme).append("://").append(serverName);
        
        if ((scheme.equals("http") && port != 80) || (scheme.equals("https") && port != 443)) {
            baseUrl.append(":").append(port);
        }
        
        // 添加context-path
        if (contextPath != null && !contextPath.isEmpty()) {
            baseUrl.append(contextPath);
        }
        
        return baseUrl.toString();
    }

    /**
     * 访问上传的图片文件
     */
    @GetMapping("/image/**")
    public void getImage(HttpServletRequest request, HttpServletResponse response) {
        // 获取请求路径中的文件路径
        String requestURI = request.getRequestURI();
        String imagePath = requestURI.substring(requestURI.indexOf("/image/") + 7);
        
        // 检查文件是否存在
        if (!localFileManager.fileExists(imagePath)) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        
        // 获取完整文件路径
        String fullPath = localFileManager.getFullPath(imagePath);
        File imageFile = new File(fullPath);
        
        // 设置响应头
        String contentType = getContentType(imageFile.getName());
        response.setContentType(contentType);
        response.setContentLength((int) imageFile.length());
        
        // 设置缓存头
        response.setHeader("Cache-Control", "max-age=3600");
        
        try (FileInputStream fis = new FileInputStream(imageFile);
             OutputStream os = response.getOutputStream()) {
            
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
            os.flush();
            
        } catch (IOException e) {
            log.error("读取图片文件失败: {}", fullPath, e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 根据文件扩展名获取Content-Type
     */
    private String getContentType(String filename) {
        String extension = getFileExtension(filename);
        switch (extension) {
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "gif":
                return "image/gif";
            case "bmp":
                return "image/bmp";
            case "webp":
                return "image/webp";
            default:
                return "application/octet-stream";
        }
    }

}
