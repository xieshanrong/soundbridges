package com.defaulttenant.soundbridges.iam.auth;

import com.defaulttenant.soundbridges.context.UserContext;
import com.defaulttenant.soundbridges.util.GlobalContext;
import com.defaulttenant.soundbridges.service.logics.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.apache.commons.lang3.StringUtils;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * NASl实现的系统扩展逻辑
 * 如果存在GetUser逻辑实现
 * @author system
 */
@Service
public class NaslSystemExtendAuthService implements AuthService {
    private static final Logger LOGGER = LoggerFactory.getLogger(NaslSystemExtendAuthService.class);

    @Resource
    private GetUserOverriddenLcap_authCustomizeService getUserOverriddenLcap_authCustomizeService;

    @Resource
    private RemoveTokenOverriddenLcap_authCustomizeService removeTokenOverriddenLcap_authCustomizeService;
    @Override
    public Map<String, String> getSession(HttpServletRequest request) {
        Map<String,String> sessionMap = new HashMap<>();
        com.netease.lowcode.auth.domain.LCAPUser o = getUserOverriddenLcap_authCustomizeService.getUserOverriddenLcap_auth();
        if (Objects.nonNull(o) && StringUtils.isNotEmpty(o.userId)) {
            UserContext.UserInfo userInfo = new UserContext.UserInfo();
            userInfo.setUserId(o.userId);
            userInfo.setUserName(o.userName);
            userInfo.setNickName(o.displayName);
            UserContext.setCurrentUserInfo(userInfo);
            UserContext.setIfRemoteUserCenter(true);
            GlobalContext.fillInCurrentUserInSessionVariable(o);
        }
        return sessionMap;
    }

    @Override
    public boolean match(HttpServletRequest request) {
        return true;
    }

    @Override
    public void clearSession(HttpServletRequest request, HttpServletResponse response) {
        removeTokenOverriddenLcap_authCustomizeService.removeTokenOverriddenLcap_auth();
    }

    @Override
    public String type() {
        return AuthManager.TYPE_NASL + "LOGIC";
    }
}
