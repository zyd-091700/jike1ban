package com.ldxy.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

/**
 * 文件上传配置属性类
 * 用于从 application.yml 中读取 file.upload 前缀的配置项
 */
@Data
@ConfigurationProperties(prefix = "file.upload")
public class FileUploadProperties {
    
    /**
     * 允许上传的文件类型列表
     * 对应配置文件中的 file.upload.allowed-types
     */
    private List<String> allowedTypes;
    
    /**
     * 单个文件最大大小限制（单位：MB）
     * 默认值：10MB
     * 对应配置文件中的 file.upload.max-file-size
     */
    private int maxFileSize = 10; // MB
    
    /**
     * 总文件大小限制（单位：MB）
     * 默认值：50MB
     * 对应配置文件中的 file.upload.max-total-size
     */
    private int maxTotalSize = 50; // MB
    
    /**
     * 文件保存路径
     * 默认值：./uploads/（当前目录下的uploads文件夹）
     * 对应配置文件中的 file.upload.save-path
     */
    private String savePath = "./uploads/";
}

