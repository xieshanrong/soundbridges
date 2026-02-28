package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.ApiReturnOfTextVoiceStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.TextVoiceBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.TextVoiceOriginalDataStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.SignService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.fdddf.IDUtil.api.IDUtil; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class TextVoiceCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private SignService signService;

    @Resource
    private AppAddrProperties appAddr;

    public String textVoice(String text) {
        TextVoiceBodyStructure body = new TextVoiceBodyStructure();
        String traceId = "";
        String timestamp = "";
        String apid = "";
        String appid = "";
        TextVoiceOriginalDataStructure originalData = new TextVoiceOriginalDataStructure();
        String baseUrl = "";
        String originalStr = "";
        String appkey = "";
        String sign = "";
        ApiReturnOfTextVoiceStructure rsp = new ApiReturnOfTextVoiceStructure();
        String uuid = "";
        String result = "";
        if (Buildins.function().hasValue(text)) {
        } else {
            return result;
        } 

        traceId = getTraIdService.getTraId(); 
        timestamp = timestampService.timestamp(); 
        apid = naslConfigurationComponent.getCustomConfig("textApId"); 
        appid = naslConfigurationComponent.getCustomConfig("textAppId"); 
        appkey = naslConfigurationComponent.getCustomConfig("textAppKey"); 
        baseUrl = naslConfigurationComponent.getCustomConfig("sysPublicBaseUrl"); 
        uuid = IDUtil.UUID(); 
        originalData.text = text; 
        originalData.codec = "PCM"; 
        originalData.notifyUrl = new StringBuilder().append(Buildins.function().toString(baseUrl)).append(Buildins.function().toString("/rest/textVoiceCallback/callback/")).append(Buildins.function().toString(uuid)).toString(); 

        originalStr = JacksonUtils.toJson(originalData); 
        sign = signService.sign(traceId, timestamp, originalStr, appid, appkey); 
        body.sign = sign; 
        body.originalData = originalData; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("文字转语音的入参：traceId为：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("；appId为：")).append(Buildins.function().toString(appid)).append(Buildins.function().toString("；apid为：")).append(Buildins.function().toString(apid)).append(Buildins.function().toString("；时间戳为：")).append(Buildins.function().toString(timestamp)).append(Buildins.function().toString("；\n请求body为：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
        rsp = ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfTextVoiceStructure>().setUrl(appAddr.getAddr().getOrDefault("abilityProduct", "") + "/api/exec/tts/voice").setOpenSsl(appAddr.getAddr().get("abilityProduct-OpenSSL")).addHeader("traceId", traceId).addHeader("timestamp", timestamp).addHeader("apId", apid).addHeader("appId", appid).addHeader("apiCode", "text_voice").addHeader("apiVersion", "1").setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfTextVoiceStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("文字转语音的入参：traceId为：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("；返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(rsp))).toString()));
        result = uuid; 
        return result;
    } 

}
