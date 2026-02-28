package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface.ApiReturnOfGenerateUrlLinkStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface.ApiReturnOfGetAccessTokenStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface.GenerateUrlLinkBodyStructure; 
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
public class GetWxUrlLinkCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    public String getWxUrlLink() {
        ApiReturnOfGetAccessTokenStructure resultToken = new ApiReturnOfGetAccessTokenStructure();
        GenerateUrlLinkBodyStructure requestUrlLinkParam = new GenerateUrlLinkBodyStructure();
        ApiReturnOfGenerateUrlLinkStructure resultUrlLink = new ApiReturnOfGenerateUrlLinkStructure();
        String resultUrlLinkUrl = "";
        resultToken = ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfGetAccessTokenStructure>().setUrl(appAddr.getAddr().getOrDefault("WeChatInterface", "") + "/cgi-bin/token").setOpenSsl(appAddr.getAddr().get("WeChatInterface-OpenSSL")).addQueryString("grant_type", "client_credential").addQueryString("appid", naslConfigurationComponent.getCustomConfig("miniProgramAppId")).addQueryString("secret", naslConfigurationComponent.getCustomConfig("miniProgramAppSecret")).setRequestMethod(HttpMethod.resolve("GET")).setReturnClazz(ApiReturnOfGetAccessTokenStructure.class)).getResult(); 
        requestUrlLinkParam.expire_type = 1L; 
        requestUrlLinkParam.expire_interval = 30L; 

        resultUrlLink = ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfGenerateUrlLinkStructure>().setUrl(appAddr.getAddr().getOrDefault("WeChatInterface", "") + "/wxa/generate_urllink").setOpenSsl(appAddr.getAddr().get("WeChatInterface-OpenSSL")).addQueryString("access_token", resultToken.access_token).setBody(requestUrlLinkParam).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGenerateUrlLinkStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getWxUrlLink回参：")).append(Buildins.function().toString(resultUrlLink)).toString()));
        if ((Buildins.function().equals(resultUrlLink.errcode, 0L))) {
            resultUrlLinkUrl = resultUrlLink.url_link; 
        } else {
        } 

        return resultUrlLinkUrl;
    } 

}
