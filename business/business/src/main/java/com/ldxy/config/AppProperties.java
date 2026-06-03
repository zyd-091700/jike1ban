package com.ldxy.config;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

/**
 * 应用配置属性类
 * 用于从 application.yml 中读取 app 前缀的配置项
 */
@Data
@Slf4j
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    
    /**
     * 业务应用信息
     */
    private Business business;
   
    /**
     * 应用版本号
     * 对应配置文件中的 app.version
     */
    private String version;
   
    /**
     * 用户列表
     * 对应配置文件中的 app.users
     */
    private List<String> users;

    /**
     * 业务应用内部类
     */
    @Data
    public static class Business {
        /**
         * 应用名称
         * 对应配置文件中的 app.business.name
         */
        private String name;
    }
}
