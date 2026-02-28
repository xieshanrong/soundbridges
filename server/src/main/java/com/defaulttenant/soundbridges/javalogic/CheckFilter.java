package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import com.defaulttenant.soundbridges.context.UserContext;
import com.defaulttenant.soundbridges.web.interceptor.RepeatedHttpServletRequestWrapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.StringUtils;
import org.apache.tomcat.util.http.fileupload.servlet.ServletFileUpload;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
public class CheckFilter implements Filter {
    private static final String LOG_REPORT = "/logReport";
    private static final String CURRENT_IP = "/getCurrentIp";
    private static final String IMPORT_END_URL = "/import";

    // 配置属性（通过setter注入）
    private SecurityFilterConfig securityFilterConfig;

    public void setSecurityFilterConfig(SecurityFilterConfig securityFilterConfig) {
        this.securityFilterConfig = securityFilterConfig;
    }

    private final ObjectMapper objectMapper = new ObjectMapper();

    private final Logger log = LoggerFactory.getLogger(CheckFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        String requestURI = httpRequest.getRequestURI();

        HttpServletResponse httpResponse = (HttpServletResponse) response;
        httpResponse.setCharacterEncoding("UTF-8");

        if (StringUtils.endsWith(requestURI, LOG_REPORT)) {
            // 校验实体文件上传的登录态
            UserContext.UserInfo currentUser = UserContext.getCurrentUser();
            log.info("看看过滤器={} ", currentUser);
            if (Objects.isNull(currentUser)) {
                httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED); 
                httpResponse.getWriter().write("当前用户未登录，权限不足！！！");
                return;
            }
        }

         if (StringUtils.endsWith(requestURI, CURRENT_IP)) {
            // 校验实体文件上传的登录态
            // httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED); 
            httpResponse.getWriter().write("");
            return;
        }

        if (StringUtils.endsWith(requestURI, IMPORT_END_URL) && ServletFileUpload.isMultipartContent(httpRequest)) {
            httpResponse.getWriter().write("该接口被禁用！！");
            return;
        }

        // 检查配置的接口路径，进行URL白名单验证
        if (shouldCheckUrl(requestURI)) {
            RepeatedHttpServletRequestWrapper wrappedRequest = new RepeatedHttpServletRequestWrapper(httpRequest);
            try {
                // 获取请求体
                String requestBody = getRequestBodyFromWrapper(wrappedRequest);

                if (StringUtils.isNotBlank(requestBody)) {
                    // 尝试解析JSON
                    try {
                        JsonNode jsonNode = objectMapper.readTree(requestBody);

                        // 检查所有配置的字段
                        for (String field : securityFilterConfig.getCheckFields()) {
                            JsonNode urlNode = jsonNode.get(field);
                            if (urlNode != null && urlNode.isTextual()) {
                                String url = urlNode.asText();
                                if (!isUrlAllowed(url)) {
                                    log.info("URL不在白名单内: {}, 接口: {}, 字段: {}", url,requestURI, field);
                                    httpResponse.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                                    httpResponse.getWriter().write(
                                            String.format("{\"error\": \"URL不在白名单内\", \"field\": \"%s\", \"code\": 400}", field)
                                    );
                                    return;
                                }
                            }
                        }
                    } catch (Exception e) {
//                        // 如果不是JSON格式，可能是表单数据，检查表单参数
//                        if (!checkFormParameters(wrappedRequest, response)) {
//                            return false;
//                        }
                    }
                } else {
//                    // 没有请求体，检查表单参数
//                    if (!checkFormParameters(wrappedRequest, response)) {
//                        return false;
//                    }
                }

                // 验证通过，用包装的请求继续处理
                chain.doFilter(wrappedRequest, response);
                return;

            } catch (Exception e) {
                log.error("URL白名单验证失败, URI: {}", requestURI, e);
                httpResponse.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                httpResponse.getWriter().write("{\"error\": \"请求参数解析失败\", \"code\": 400}");
                return ;
            }
        }

        // 继续调用过滤器链，保证请求继续向后传递
        chain.doFilter(request, response);
    }

    /**
     * 从包装的请求中获取请求体
     */
    private String getRequestBodyFromWrapper(RepeatedHttpServletRequestWrapper wrappedRequest) throws IOException {
        BufferedReader reader = wrappedRequest.getReader();
        StringBuilder stringBuilder = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            stringBuilder.append(line);
        }
        return stringBuilder.toString();
    }

    /**
     * 检查表单参数中的URL字段
     */
    private boolean checkFormParameters(RepeatedHttpServletRequestWrapper request, HttpServletResponse response)
            throws IOException {
        Map<String, String[]> parameterMap = request.getParameterMap();

        for (String field : securityFilterConfig.getCheckFields()) {
            String[] values = parameterMap.get(field);
            if (values != null && values.length > 0) {
                String url = values[0];
                if (StringUtils.isNotBlank(url) && !isUrlAllowed(url)) {
                    log.warn("URL不在白名单内: {}, 接口: {}, 字段: {}", url, request.getRequestURI(), field);
                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    response.getWriter().write(
                            String.format("{\"error\": \"URL不在白名单内\", \"field\": \"%s\", \"code\": 400}", field)
                    );
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * 判断当前请求URI是否需要检查URL白名单
     */
    private boolean shouldCheckUrl(String requestURI) {
        if (securityFilterConfig == null || securityFilterConfig.getUrlCheckPaths() == null) {
            return false;
        }

        return securityFilterConfig.getUrlCheckPaths().stream()
                .anyMatch(path -> StringUtils.contains(requestURI, path));
    }

    /**
     * 验证URL是否在白名单内
     */
    private boolean isUrlAllowed(String url) {
        if (StringUtils.isBlank(url)) {
            return true; // 空URL允许通过
        }

        try {
            URI uri = new URI(url);
            String host = uri.getHost();

            if (host == null) {
                return false;
            }

            // 检查是否在白名单中
            for (String allowedDomain : securityFilterConfig.getAllowedDomains()) {
                if (host.equals(allowedDomain) || host.endsWith("." + allowedDomain)) {
                    return true;
                }
            }

            log.warn("URL不在白名单内: {}", url);
            return false;

        } catch (URISyntaxException e) {
            log.warn("URL格式错误: {}", url, e);
            return false;
        }
    }
}