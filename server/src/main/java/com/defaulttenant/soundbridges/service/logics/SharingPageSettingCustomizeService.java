package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.javalogic.WechatCreateSignature; 
import com.defaulttenant.soundbridges.javalogic.WechatGetAccessToken; 
import com.defaulttenant.soundbridges.javalogic.WechatGetJsapiTicket; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.HashMap; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class SharingPageSettingCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private WechatGetAccessToken wechatGetAccessToken;

    @Autowired
    private WechatGetJsapiTicket wechatGetJsapiTicket;

    @Autowired
    private WechatCreateSignature wechatCreateSignature;

    public Map<String, String> sharingPageSetting(String url) {
        String accessToken = "";
        String jsapiTicket = "";
        Map<String, String> result = new HashMap<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("sharingPageSetting====url:")).append(Buildins.function().toString(url)).toString()));
        accessToken = wechatGetAccessToken.wechatGetAccessToken(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("sharingPageSetting====access_token:")).append(Buildins.function().toString(accessToken)).toString()));
        jsapiTicket = wechatGetJsapiTicket.wechatGetJsapiTicket(accessToken); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("sharingPageSetting====jsapiTicket:")).append(Buildins.function().toString(jsapiTicket)).toString()));
        result = wechatCreateSignature.wechatCreateSignature(url, jsapiTicket); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("sharingPageSetting====signature:")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
