package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface.ApiReturnOfGetAccessTokenStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface.ApiReturnOfGetShortLinkStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface.GetShortLinkBodyStructure; 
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
public class GetWxShortLinkCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    public String getWxShortLink() {
        ApiReturnOfGetAccessTokenStructure resultToken = new ApiReturnOfGetAccessTokenStructure();
        GetShortLinkBodyStructure requestShortLinkParam = new GetShortLinkBodyStructure();
        ApiReturnOfGetShortLinkStructure resultShortLink = new ApiReturnOfGetShortLinkStructure();
        String resultShortLinkUrl = "";
        resultToken = ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfGetAccessTokenStructure>().setUrl(appAddr.getAddr().getOrDefault("WeChatInterface", "") + "/cgi-bin/token").setOpenSsl(appAddr.getAddr().get("WeChatInterface-OpenSSL")).addQueryString("grant_type", "client_credential").addQueryString("appid", naslConfigurationComponent.getCustomConfig("miniProgramAppId")).addQueryString("secret", naslConfigurationComponent.getCustomConfig("miniProgramAppSecret")).setRequestMethod(HttpMethod.resolve("GET")).setReturnClazz(ApiReturnOfGetAccessTokenStructure.class)).getResult(); 
        requestShortLinkParam.is_permanent = true; 
        requestShortLinkParam.page_title = "中移无障碍"; 
        requestShortLinkParam.page_url = "pages/videoReading/index"; 

        resultShortLink = ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfGetShortLinkStructure>().setUrl(appAddr.getAddr().getOrDefault("WeChatInterface", "") + "/wxa/genwxashortlink").setOpenSsl(appAddr.getAddr().get("WeChatInterface-OpenSSL")).addQueryString("access_token", resultToken.access_token).setBody(requestShortLinkParam).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGetShortLinkStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getWxShortLink回参：")).append(Buildins.function().toString(resultShortLink)).toString()));
        if ((Buildins.function().equals(resultShortLink.errcode, 0L))) {
            resultShortLinkUrl = resultShortLink.link; 
        } else {
        } 

        return resultShortLinkUrl;
    } 

}
