package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.asr.ApiReturnOfSenseVoice2Structure; 
import com.defaulttenant.soundbridges.domain.structure.apis.asr.AsrDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.asr.SenseVoice2BodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetBase64StrService; 
import com.defaulttenant.soundbridges.javalogic.GetCsidService; 
import com.defaulttenant.soundbridges.javalogic.GetTimeStampService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.Md5HexService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class AsrSpeechToTextCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private GetCsidService getCsidService;

    @Autowired
    private GetTimeStampService getTimeStampService;

    @Autowired
    private GetBase64StrService getBase64StrService;

    @Autowired
    private Md5HexService md5HexService;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfSenseVoice2Structure asrSpeechToText(String filename, String content) {
        SenseVoice2BodyStructure body = new SenseVoice2BodyStructure();
        AsrDataStructure data = new AsrDataStructure();
        List<AsrDataStructure> listData = new ArrayList<>();
        String engineId = "";
        String modelList = "";
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        String appkey = "";
        String appname = "";
        String uuid = "";
        LambdaParamWrapper<String> csid = new LambdaParamWrapper<>("");
        String timeStr = "";
        Map<String, String> map = new HashMap<>();
        String mapStr = "";
        String baseStr = "";
        String checkSumStr = "";
        String xCheckSum = "";
        ApiReturnOfSenseVoice2Structure result = new ApiReturnOfSenseVoice2Structure();
        engineId = "paraformer"; 
        appid.param = naslConfigurationComponent.getCustomConfig("asrAppId"); 
        appkey = naslConfigurationComponent.getCustomConfig("asrAppkey"); 
        appname = naslConfigurationComponent.getCustomConfig("asrAppName"); 
        uuid = getTraIdService.getTraId(); 
        csid.param = getCsidService.getCsid(appid.param, appname, uuid); 
        timeStr = getTimeStampService.getTimeStamp(); 
        map = Buildins.function().newWithInitiation(new HashMap<String, String>(), _map1 -> {
    _map1.put("appid", appid.param);
    _map1.put("csid", csid.param);
} ); 
        mapStr = JacksonUtils.toJson(map); 
        baseStr = getBase64StrService.getBase64Str(mapStr); 
        checkSumStr = new StringBuilder().append(Buildins.function().toString(appkey)).append(Buildins.function().toString(timeStr)).append(Buildins.function().toString(baseStr)).toString(); 
        xCheckSum = md5HexService.md5Hex(checkSumStr); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("面对面语音转文字-用户id:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",asr语音转文字入参模型ID：")).append(Buildins.function().toString(JacksonUtils.toJson(engineId))).append(Buildins.function().toString(",\nX-CheckSum为：")).append(Buildins.function().toString(xCheckSum)).append(Buildins.function().toString("，X-Server-Param为")).append(Buildins.function().toString(baseStr)).toString()));
        data.filename = filename; 
        data.content = content; 
        data.engineId = engineId; 

        Buildins.function().add(listData, data);
        body.data = listData; 

        result = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfSenseVoice2Structure>().setUrl(appAddr.getAddr().getOrDefault("asr", "") + "/groupaceBwaXq/tingzhang/zspt/common-sensevoice/audio/sensevoice/v1/request").setOpenSsl(appAddr.getAddr().get("asr-OpenSSL")).addHeader("appKey", appkey).addHeader("X-Server-Param", baseStr).addHeader("X-CurTime", timeStr).addHeader("X-CheckSum", xCheckSum).addHeader("content-type", "application/json").addHeader("x-callback-url", "http://10.5.174.27:8888/test").setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfSenseVoice2Structure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("面对面语音转文字-用户id:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",asr语音转文字结果：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
