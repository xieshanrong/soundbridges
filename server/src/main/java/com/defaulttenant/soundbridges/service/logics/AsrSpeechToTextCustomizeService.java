package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.domain.structure.apis.asr.AsrDataStructure; 
import java.util.List; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import javax.annotation.Resource; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.domain.structure.apis.asr.ApiReturnOfAsrStructure; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.domain.structure.apis.asr.AsrBodyStructure; 
import org.springframework.http.HttpMethod; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 

@Service
public class AsrSpeechToTextCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfAsrStructure asrSpeechToText(String filename, String content) {
        AsrBodyStructure body = new AsrBodyStructure();
        AsrDataStructure data = new AsrDataStructure();
        List<AsrDataStructure> listData = new ArrayList<>();
        ApiReturnOfAsrStructure result = new ApiReturnOfAsrStructure();
        data.filename = filename; 
        data.content = content; 

        CommonFunctionUtil.add(listData, data);
        body.data = listData; 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("asr语音转文字入参：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(body))).toString()));
        result = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfAsrStructure>().setUrl(appAddr.getAddr().getOrDefault("asr", "") + "/asr").setOpenSsl(appAddr.getAddr().get("asr-OpenSSL")).setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfAsrStructure.class)).getResult(); 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("asr语音转文字结果：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
