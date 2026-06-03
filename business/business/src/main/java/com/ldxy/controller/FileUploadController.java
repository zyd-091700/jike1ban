package com.ldxy.controller;

import com.ldxy.config.FileUploadProperties;
import com.ldxy.util.FileUploadValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

/**
 * 文件上传控制器
 * 处理文件上传请求，包括文件校验和保存
 */
@Slf4j
@RestController
@RequestMapping("/file")
public class FileUploadController {
    
    /**
     * 文件上传配置属性
     * 包含允许的文件类型、大小限制、保存路径等配置
     */
    @Autowired
    private FileUploadProperties uploadProps;
    
    /**
     * 文件上传校验器
     * 用于校验文件的类型、大小等是否符合要求
     */
    @Autowired
    private FileUploadValidator validator;
    
    /**
     * 文件上传接口
     * @param file 上传的文件
     * @return 上传结果信息
     */
    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) {
        log.info("开始处理文件上传: {}", file.getOriginalFilename());
        
        // 1. 使用校验器校验文件（类型、大小等）
        validator.validate(file.getOriginalFilename(), file.getSize());
        
        // 2. 保存文件到指定目录
        try {
            // 创建保存目录（如果不存在）
            File saveDir = new File(uploadProps.getSavePath());
            if (!saveDir.exists()) {
                log.info("创建上传目录: {}", saveDir.getAbsolutePath());
                saveDir.mkdirs();
            }
            
            // 构建目标文件路径
            File destFile = new File(uploadProps.getSavePath() + "/" + file.getOriginalFilename());
            log.info("保存文件到: {}", destFile.getAbsolutePath());
            
            // 转移文件到目标位置
            file.transferTo(destFile);
            
            log.info("文件上传成功: {}", file.getOriginalFilename());
            return "上传成功";
        } catch (Exception e) {
            log.error("文件上传失败: {}, 错误信息: {}", file.getOriginalFilename(), e.getMessage());
            return "上传失败: " + e.getMessage();
        }
    }
}
