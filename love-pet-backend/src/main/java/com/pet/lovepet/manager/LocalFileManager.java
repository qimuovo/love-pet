package com.pet.lovepet.manager;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/**
 * 本地文件管理器
 */
@Component
@Slf4j
public class LocalFileManager {

    @Value("${file.upload.path:uploads}")
    private String uploadPath;

    /**
     * 保存文件到本地
     * @param file 要保存的文件
     * @param category 文件分类（如：avatar, pet, etc.）
     * @return 文件的相对路径
     */
    public String saveFile(File file, String category) throws IOException {
        // 创建日期目录
        String datePath = new SimpleDateFormat("yyyy/MM/dd").format(new Date());
        String uploadDir = uploadPath + File.separator + category + File.separator + datePath;
        
        // 确保目录存在
        Path uploadDirPath = Paths.get(uploadDir);
        if (!Files.exists(uploadDirPath)) {
            Files.createDirectories(uploadDirPath);
        }

        // 生成唯一文件名
        String originalName = file.getName();
        String extension = getFileExtension(originalName);
        String newFileName = UUID.randomUUID().toString() + "." + extension;
        
        // 目标文件路径
        String targetPath = uploadDir + File.separator + newFileName;
        Path target = Paths.get(targetPath);
        
        // 复制文件
        Files.copy(file.toPath(), target);
        
        // 返回相对路径
        String relativePath = category + "/" + datePath.replace("\\", "/") + "/" + newFileName;
        log.info("文件保存成功: {}", relativePath);
        
        return relativePath;
    }

    /**
     * 删除文件
     * @param relativePath 文件的相对路径
     * @return 是否删除成功
     */
    public boolean deleteFile(String relativePath) {
        try {
            String fullPath = uploadPath + File.separator + relativePath.replace("/", File.separator);
            Path filePath = Paths.get(fullPath);
            
            if (Files.exists(filePath)) {
                Files.delete(filePath);
                log.info("文件删除成功: {}", relativePath);
                return true;
            } else {
                log.warn("文件不存在: {}", relativePath);
                return false;
            }
        } catch (IOException e) {
            log.error("文件删除失败: {}", relativePath, e);
            return false;
        }
    }

    /**
     * 检查文件是否存在
     * @param relativePath 文件的相对路径
     * @return 文件是否存在
     */
    public boolean fileExists(String relativePath) {
        String fullPath = uploadPath + File.separator + relativePath.replace("/", File.separator);
        return Files.exists(Paths.get(fullPath));
    }

    /**
     * 获取文件的完整路径
     * @param relativePath 文件的相对路径
     * @return 文件的完整路径
     */
    public String getFullPath(String relativePath) {
        return uploadPath + File.separator + relativePath.replace("/", File.separator);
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
     * 创建上传根目录
     */
    public void createUploadDirectory() {
        try {
            Path uploadDir = Paths.get(uploadPath);
            if (!Files.exists(uploadDir)) {
                Files.createDirectories(uploadDir);
                log.info("创建上传目录: {}", uploadPath);
            }
        } catch (IOException e) {
            log.error("创建上传目录失败: {}", uploadPath, e);
        }
    }
}