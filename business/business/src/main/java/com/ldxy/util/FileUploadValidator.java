package com.ldxy.util;

import com.ldxy.config.FileUploadProperties;
import lombok.extern.slf4j.Slf4j;

/**
 * 文件上传校验器
 * 用于校验文件的类型、大小等是否符合要求
 */
@Slf4j
public class FileUploadValidator {
    
    private final FileUploadProperties properties;
    
    public FileUploadValidator(FileUploadProperties properties) {
        this.properties = properties;
    }
    
    /**
     * 校验文件上传
     * @param fileName 文件名
     * @param fileSize 文件大小（字节）
     */
    public void validate(String fileName, long fileSize) {
        log.info("开始校验文件: {}, 大小: {} bytes", fileName, fileSize);
        
        // 校验文件名
        if (fileName == null || fileName.isEmpty()) {
            log.error("文件名为空");
            throw new IllegalArgumentException("文件名不能为空");
        }
        
        // 校验文件类型
        String fileExtension = getFileExtension(fileName);
        if (!properties.getAllowedTypes().contains(fileExtension.toLowerCase())) {
            log.error("不支持的文件类型: {}", fileExtension);
            throw new IllegalArgumentException("不支持的文件类型: " + fileExtension);
        }
        
        // 校验文件大小
        long maxFileSizeBytes = properties.getMaxFileSize() * 1024L * 1024L; // 转换为字节
        if (fileSize > maxFileSizeBytes) {
            log.error("文件大小超过限制: {} bytes, 最大允许: {} MB", fileSize, properties.getMaxFileSize());
            throw new IllegalArgumentException("文件大小超过限制，最大允许: " + properties.getMaxFileSize() + "MB");
        }
        
        log.info("文件校验通过: {}", fileName);
    }
    
    /**
     * 获取文件扩展名
     */
    private String getFileExtension(String fileName) {
        int lastDotIndex = fileName.lastIndexOf(".");
        if (lastDotIndex == -1) {
            return "";
        }
        return fileName.substring(lastDotIndex + 1);
    }
}
