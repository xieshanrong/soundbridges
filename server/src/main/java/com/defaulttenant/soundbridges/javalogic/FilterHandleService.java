package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import com.defaulttenant.soundbridges.service.logics.CheckTempTokenCustomizeService;
import com.defaulttenant.soundbridges.service.logics.GetTempTokenCustomizeService;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.defaulttenant.soundbridges.config.Constants;
import com.defaulttenant.soundbridges.context.UserContext;
import com.defaulttenant.soundbridges.domain.enumeration.ErrorCodeEnum;
import com.defaulttenant.soundbridges.exception.ErrorManager;
import com.defaulttenant.soundbridges.service.system.UserServiceFactory;
import com.defaulttenant.soundbridges.web.ApiReturn;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity;
import com.defaulttenant.soundbridges.domain.structure.TokenParamStructure;  

import javax.annotation.Resource;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.netease.lowcode.security.common.SecurityConstants.LOGIC_IDENTIFIER_SEPARATOR;

//TODO：可在此处引入通用的工具类

/**
 * 扩展逻辑编写说明：
 * 1、需要手动将包名.类名配置到扩展逻辑属性中；
 * 2、@Service后不要有实例名称声明；
 * 3、暂不支持三方jar包的使用。
 */
@Order(1)
@WebFilter(filterName = "extAuthFilter")
public class FilterHandleService implements Filter {

    //private static final Logger log = LoggerFactory.getLogger(FilterHandleService.class);
    private static final Logger log = LoggerFactory.getLogger("LCAP_EXTENSION_LOGGER");

    private ObjectMapper objectMapper = new ObjectMapper();

    @Value("${custom.whiteUrlList}")
    private String whiteUrlList;
    @Value("${custom.filterUrlList}")
    private String filterUrlList;

    @Value("${custom.duplicateLoginList}")
    private String duplicateLoginList;
    
    @Resource
    private MessageSource messageSource;
    @Resource
    private UserServiceFactory userServiceFactory;
    
    @Resource
    private CheckTempTokenCustomizeService checkTempTokenCustomizeService;
    @Resource
    private GetTempTokenCustomizeService getTempTokenCustomizeService;

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        String path = request.getRequestURI();
        String contextPath = request.getContextPath();
        path = path.substring(contextPath.length());
        String method = request.getMethod().toUpperCase();
        String logicIdentifier = path + LOGIC_IDENTIFIER_SEPARATOR + method;
         log.info("白名单地址:{},拦截地址:{},请求url:{}",whiteUrlList,filterUrlList,logicIdentifier);
        //白名单直接放
        if (StringUtils.isNotEmpty(whiteUrlList)) {
            String[] split = whiteUrlList.split(",");
            for (String str : split) {
                if (logicIdentifier.startsWith(str)) {
                    chain.doFilter(servletRequest, response);
                    return;
                }
            }
        }
        //需要拦截的地址
        if (StringUtils.isNotEmpty(filterUrlList)) {
            String[] split = filterUrlList.split(",");
            boolean shouldIntercept = false;
            for (String prefix : split) {
                if (logicIdentifier.startsWith(prefix)) {
                    shouldIntercept = true;
                    break;
                }
            }

            if (!shouldIntercept) {
                chain.doFilter(servletRequest, response);
                return;
            }
        }
        //判断当前是否有token有token再进行后续逻辑
        HttpServletResponse responsenewData = (HttpServletResponse) response;
        UserContext.UserInfo currentUserInfoData = UserContext.getCurrentUserInfo();

    // String  userIdData = currentUserInfoData.getUserId();
    //  String   userNameData = currentUserInfoData.getUserName();
        String userIdData = null;
        String userNameData = null;
        if (currentUserInfoData != null) {
            userIdData = currentUserInfoData.getUserId();
            userNameData = currentUserInfoData.getUserName();
        } else {
        
        }
        
         String accessTokenData = request.getHeader(Constants.AUTH_FILTER_HEADER_AUTHORIZATION);
        if (org.springframework.util.StringUtils.isEmpty(accessTokenData)) {
            Cookie[] cookiesData = request.getCookies();
            if (null != cookiesData) {
                for (Cookie cookie : cookiesData) {
                    if (Constants.AUTH_FILTER_HEADER_AUTHORIZATION.equalsIgnoreCase(cookie.getName())) {
                        accessTokenData = cookie.getValue();
                        break;
                    }
                }
            }
        }
        SoundBridgesTempTokenEntity soundBridgesTempTokenEntity = new SoundBridgesTempTokenEntity();
        soundBridgesTempTokenEntity.setUserId(userIdData);
        soundBridgesTempTokenEntity.setToken(accessTokenData);
        soundBridgesTempTokenEntity.setUserName(userNameData);
        TokenParamStructure tempToken = getTempTokenCustomizeService.getTempToken(soundBridgesTempTokenEntity);
        Boolean isValue = tempToken.getIsValue();
        if(!isValue && !org.springframework.util.StringUtils.isEmpty(userIdData)){
        
                    responsenewData.setContentType(Constants.AUTH_FILTER_HEADER_CONTENT_TYPE);
                    responsenewData.setStatus(HttpStatus.OK.value());
                    String message = "您的登录已过期，请重新进行登录";
                    ApiReturn<Object> apiReturn = ApiReturn.ofError(401, ErrorManager.ofError(message), message);
                    responsenewData.getWriter().write(objectMapper.writeValueAsString(apiReturn));
                    return;
        }
        log.info("isUserNotLogin:{}", isUserNotLogin(request));
        if (isUserNotLogin(request)) {
            log.info("进  isUserNotLogin  ");
            processNotLoginResponse(path, response);
            return;
        }else{
            //放过的地址
            if (StringUtils.isNotEmpty(duplicateLoginList)) {
                String[] split = duplicateLoginList.split(",");
                for (String str : split) {
                    if (logicIdentifier.startsWith(str)) {
                        chain.doFilter(servletRequest, response);
                        return;
                    }
                }
            }

            try {
                String accessToken = request.getHeader(Constants.AUTH_FILTER_HEADER_AUTHORIZATION);
                if (org.springframework.util.StringUtils.isEmpty(accessToken)) {
                    Cookie[] cookies = request.getCookies();
                    if (null != cookies) {
                        for (Cookie cookie : cookies) {
                            if (Constants.AUTH_FILTER_HEADER_AUTHORIZATION.equalsIgnoreCase(cookie.getName())) {
                                accessToken = cookie.getValue();
                                break;
                            }
                        }
                    }
                }
                UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
                String userId = currentUserInfo.getUserId();

                //已经登录处理
                Boolean aBoolean = checkTempTokenCustomizeService.checkTempToken(userId, accessToken);

                
                log.info("aBoolean:{}  ，userId：{} ",aBoolean, userId);
                if(aBoolean){
                    //有旧登录  重复登陆  直接返回数据
                    HttpServletResponse responsenew = (HttpServletResponse) response;
                    responsenew.setContentType(Constants.AUTH_FILTER_HEADER_CONTENT_TYPE);
                    responsenew.setStatus(HttpStatus.OK.value());
                    String message = "检测到用户重复登录，当前将退出系统！";
                    ApiReturn<Object> apiReturn = ApiReturn.ofError(601, ErrorManager.ofError(message), message);
                    responsenew.getWriter().write(objectMapper.writeValueAsString(apiReturn));
                    return;
                }
            }catch (Exception e){
                 log.error("重复登录检测异常 e:", e);
            }
        }

        chain.doFilter(servletRequest, response);
    }

    private boolean isUserNotLogin(HttpServletRequest servletRequest) {
        String accessToken = servletRequest.getHeader(Constants.AUTH_FILTER_HEADER_AUTHORIZATION);
        if (org.springframework.util.StringUtils.isEmpty(accessToken)) {
            Cookie[] cookies = servletRequest.getCookies();
            if (null != cookies) {
                for (Cookie cookie : cookies) {
                    if (Constants.AUTH_FILTER_HEADER_AUTHORIZATION.equalsIgnoreCase(cookie.getName())) {
                        accessToken = cookie.getValue();
                        break;
                    }
                }
            }
        }
        return Objects.isNull(UserContext.getCurrentUserInfo()) ||
                !userServiceFactory.getTargetService().verifyWrapperToken(servletRequest, accessToken);
    }

    private void processNotLoginResponse(String path, ServletResponse servletResponse) throws IOException {
        log.info("过滤器测试--0",Constants.SYSTEM_AUTHENTICATED_SPECIAL_APIS.stream().anyMatch(s -> path.startsWith(s)));
        if (Constants.SYSTEM_AUTHENTICATED_SPECIAL_APIS.stream().anyMatch(s -> path.startsWith(s))) {
            
            log.info("过滤器测试--1:{}",path);
            processNotLoginResponseV2(servletResponse);
        } else {
            log.info("过滤器测试--2:{}",path);
            HttpServletResponse response = (HttpServletResponse) servletResponse;
            response.setContentType(Constants.AUTH_FILTER_HEADER_CONTENT_TYPE);
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            String message = messageSource.getMessage(ErrorCodeEnum.NO_PERMISSION_ACCESS_RESOURCE.code, null, ErrorCodeEnum.NO_PERMISSION_ACCESS_RESOURCE.code, LocaleContextHolder.getLocale());
            ApiReturn<Object> apiReturn = ApiReturn.ofError(HttpStatus.UNAUTHORIZED.value(), ErrorManager.ofAuthUnAuthorizedError(message), message);
            response.getWriter().write(objectMapper.writeValueAsString(apiReturn));
        }
    }


    private void processNotLoginResponseV2(ServletResponse servletResponse) throws IOException {
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        response.setContentType(Constants.AUTH_FILTER_HEADER_CONTENT_TYPE);
        response.setStatus(HttpStatus.OK.value());
        response.getWriter().write("");
    }

    public void filterHandle() {
        //TODO：此处可编写自定义Java代码
    }
}