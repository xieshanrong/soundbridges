package com.defaulttenant.soundbridges.service.logics; 

import com.cola.backendTracking.api.LogApi; 
import com.cola.backendTracking.model.LogRsaParam; 
import com.cola.backendTracking.model.LogRsp; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.structure.UserInfoH5Structure; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetUserInfoH5CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private LogApi logApi;

    public UserInfoH5Structure getUserInfoH5(LCAPUser userInfo) {
        LogRsaParam logParam = new LogRsaParam();
        LogRsp result = new LogRsp();
        UserInfoH5Structure userInfoH5 = new UserInfoH5Structure();
        LCAP_LOGGER.info(Buildins.function().toString("更新了吗？"));
        if (Buildins.function().hasValue(userInfo.phone)) {
            userInfoH5.phone = userInfo.phone; 
            LCAP_LOGGER.info(Buildins.function().toString("日志输出1"));
            logParam.text = aesDecService.aesDec(userInfo.phone); 

            LCAP_LOGGER.info(Buildins.function().toString("日志输出2"));
            result = logApi.logRsaEncode(logParam); 
            LCAP_LOGGER.info(Buildins.function().toString("日志输出3"));
            if ((Buildins.function().equals(result.code, "0"))) {
                userInfoH5.rsaPhone = result.msg; 
            } else {
            } 

        } else {
        } 

        if (Buildins.function().hasValue(userInfo.userId)) {
            userInfoH5.userId = userInfo.userId; 
        } else {
        } 

        if (Buildins.function().hasValue(userInfo.densePhone)) {
            userInfoH5.densePhone = userInfo.densePhone; 
        } else {
        } 

        if (Buildins.function().hasValue(userInfo.openid)) {
            userInfoH5.openid = userInfo.openid; 
        } else {
        } 

        if (Buildins.function().hasValue(userInfo.id)) {
            userInfoH5.id = userInfo.id; 
        } else {
        } 

        if (Buildins.function().hasValue(userInfo.userName)) {
            userInfoH5.userName = userInfo.userName; 
        } else {
        } 

        return userInfoH5;
    } 

}
