package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//TODO：可在此处引入通用的工具类
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import javax.servlet.DispatcherType;

@Configuration
public class CheckFilterConfig {

    @Autowired
    private SecurityFilterConfig securityFilterConfig;

    @Bean
    public FilterRegistrationBean<CheckFilter> uploadCheckFilterRegistration() {
        FilterRegistrationBean<CheckFilter> registration = new FilterRegistrationBean<>();

        CheckFilter checkFilter = new CheckFilter();
        checkFilter.setSecurityFilterConfig(securityFilterConfig);

        registration.setFilter(checkFilter);
        registration.addUrlPatterns("/*");
        registration.setName("checkFilter");
        registration.setOrder(1);
        return registration;
    }
}