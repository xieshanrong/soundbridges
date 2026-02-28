package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface.ApiReturnOfGenerateSchemeStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface.ApiReturnOfGetAccessTokenStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface.GenerateSchemeBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class GetWxSchemeCodeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    public String getWxSchemeCode() {
        ApiReturnOfGetAccessTokenStructure resultToken = new ApiReturnOfGetAccessTokenStructure();
        GenerateSchemeBodyStructure requestParam = new GenerateSchemeBodyStructure();
        ApiReturnOfGenerateSchemeStructure resultSchemeCode = new ApiReturnOfGenerateSchemeStructure();
        String resultSchemeCodeUrl = "";
        resultToken = ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfGetAccessTokenStructure>().setUrl(appAddr.getAddr().getOrDefault("WeChatInterface", "") + "/cgi-bin/token").setOpenSsl(appAddr.getAddr().get("WeChatInterface-OpenSSL")).addQueryString("grant_type", "client_credential").addQueryString("appid", naslConfigurationComponent.getCustomConfig("miniProgramAppId")).addQueryString("secret", naslConfigurationComponent.getCustomConfig("miniProgramAppSecret")).setRequestMethod(HttpMethod.resolve("GET")).setReturnClazz(ApiReturnOfGetAccessTokenStructure.class)).getResult(); 
        requestParam.is_expire = true; 
        requestParam.expire_type = 1L; 
        requestParam.expire_interval = 30L; 

        resultSchemeCode = ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfGenerateSchemeStructure>().setUrl(appAddr.getAddr().getOrDefault("WeChatInterface", "") + "/wxa/generatescheme").setOpenSsl(appAddr.getAddr().get("WeChatInterface-OpenSSL")).addQueryString("access_token", resultToken.access_token).setBody(requestParam).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGenerateSchemeStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getWxSchemeCode回参：")).append(Buildins.function().toString(resultSchemeCode)).toString()));
        if ((Buildins.function().equals(resultSchemeCode.errcode, 0L))) {
            resultSchemeCodeUrl = resultSchemeCode.openlink; 
        } else {
        } 

        return resultSchemeCodeUrl;
    } 

}
