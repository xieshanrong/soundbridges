package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @BelongsProject: server
 * @BelongsPackage: com.defaulttenant.soundbridges.config
 * @Author: jiangkang
 * @CreateTime: 2025-10-17  10:09
 * @Description: TODO
 * @Version: 1.0
 */
@Component
@ConfigurationProperties(prefix = "custom")
public class SecurityFilterConfig {

    /**
     * 需要检查URL白名单的接口路径列表
     */
    private List<String> urlCheckPaths = Arrays.asList(
            "pictureAndVideoAnalysis",
            "reviewRating"
    );

    /**
     * 允许的域名白名单
     */
    private List<String> allowedDomains = Arrays.asList(
            "yyq.ability.yun.139.com",
            "dev09-defaulttenant.cmic.site"
    );

    /**
     * 需要检查的请求体字段名
     */
    private List<String> checkFields = Arrays.asList("url", "audioRspUrl", "imageUrl", "videoUrl");

    // 添加 setter 方法来处理逗号分隔的字符串
    public void setUrlCheckPaths(String urlCheckPaths) {
        this.urlCheckPaths = Arrays.asList(urlCheckPaths.split(","));
    }

    public void setAllowedDomains(String allowedDomains) {
        this.allowedDomains = Arrays.asList(allowedDomains.split(","));
    }

    public void setCheckFields(String checkFields) {
        this.checkFields = Arrays.asList(checkFields.split(","));
    }

    // 保留原有的 setter 方法
    public void setUrlCheckPaths(List<String> urlCheckPaths) {
        this.urlCheckPaths = urlCheckPaths;
    }

    public void setAllowedDomains(List<String> allowedDomains) {
        this.allowedDomains = allowedDomains;
    }

    public void setCheckFields(List<String> checkFields) {
        this.checkFields = checkFields;
    }

    // getter 方法保持不变
    public List<String> getUrlCheckPaths() {
        return urlCheckPaths;
    }

    public List<String> getAllowedDomains() {
        return allowedDomains;
    }

    public List<String> getCheckFields() {
        return checkFields;
    }
}