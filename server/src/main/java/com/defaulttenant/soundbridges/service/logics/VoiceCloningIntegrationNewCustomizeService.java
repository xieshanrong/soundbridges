package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.TimbreSynthesisWhitelistEntity; 
import com.defaulttenant.soundbridges.domain.structure.VoiceResultStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.ApiReturnOfPcUploadFileRequestStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.ApiReturnOfGetVoiceCloningIntegrationStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.GetVoiceCloningIntegrationBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.Base64SizeService; 
import com.defaulttenant.soundbridges.javalogic.GetBase64StrService; 
import com.defaulttenant.soundbridges.javalogic.GetCsidService; 
import com.defaulttenant.soundbridges.javalogic.GetTimeStampService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.Md5HexService; 
import com.defaulttenant.soundbridges.javalogic.UploadSecondService; 
import com.defaulttenant.soundbridges.javalogic.UrlBase64Service; 
import com.defaulttenant.soundbridges.repository.VoiceCloningIntegrationNewCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.BlessingTemplateEntityService; 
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
public class VoiceCloningIntegrationNewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private BlessingTemplateEntityService blessingTemplateEntityService;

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

    @Autowired
    private VoiceCloningIntegrationNewCustomizeServiceMapper voiceCloningIntegrationNewCustomizeServiceMapper;

    @Autowired
    private GetExpireYunPanCustomizeService getExpireYunPanCustomizeService;

    @Autowired
    private GetFileUrlByUserIdCustomizeService getFileUrlByUserIdCustomizeService;

    @Autowired
    private UrlBase64Service urlBase64Service;

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private CloudUploadFirstStageCustomizeService cloudUploadFirstStageCustomizeService;

    @Autowired
    private Base64SizeService base64SizeService;

    @Autowired
    private UploadSecondService uploadSecondService;

    public VoiceResultStructure voiceCloningIntegrationNew(Long templateId) {
        GetVoiceCloningIntegrationBodyStructure body = new GetVoiceCloningIntegrationBodyStructure();
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        String appkey = "";
        String appname = "";
        String uuid = "";
        LambdaParamWrapper<String> csid = new LambdaParamWrapper<>("");
        Map<String, String> map = new HashMap<>();
        String mapStr = "";
        String baseStr = "";
        String timeStr = "";
        String checkSumStr = "";
        String xCheckSum = "";
        String modelId = "";
        List<TimbreSynthesisWhitelistEntity> whiteData = new ArrayList<>();
        String phone = "";
        String userId = "";
        String isExpire = "";
        ApiReturnOfGetVoiceCloningIntegrationStructure voiceCIResult = new ApiReturnOfGetVoiceCloningIntegrationStructure();
        List<CloudDiskRecordEntity> dataList = new ArrayList<>();
        CloudDiskRecordEntity head = new CloudDiskRecordEntity();
        String urlResult = "";
        String content = "";
        String text = "";
        ApiReturnOfPcUploadFileRequestStructure resultCloudFirstStage = new ApiReturnOfPcUploadFileRequestStructure();
        Boolean uploadResult = false;
        VoiceResultStructure result = new VoiceResultStructure();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        phone = Buildins.function().mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "Phone"); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用voiceCloningIntegrationNew入参templateId：")).append(Buildins.function().toString(templateId)).append(Buildins.function().toString("，userId：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，ph:")).append(Buildins.function().toString(phone)).toString()));
        text = blessingTemplateEntityService.get(templateId).content; 
        appid.param = naslConfigurationComponent.getCustomConfig("asrAppId"); 
        appkey = naslConfigurationComponent.getCustomConfig("mixAppKey"); 
        appname = naslConfigurationComponent.getCustomConfig("mixApiUrl"); 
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
        whiteData = Buildins.function().listTransform(voiceCloningIntegrationNewCustomizeServiceMapper.getAnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65(phone), (item) -> item.timbreSynthesisWhitelist); 
        if ((Buildins.function().length(whiteData).compareTo(0L) > 0)) {
            modelId = "1"; 
        } else {
            modelId = "3"; 
        } 

        isExpire = getExpireYunPanCustomizeService.getExpireYunPan(); 
        if ((Buildins.function().equals(isExpire, "1"))) {
            dataList = Buildins.function().listTransform(voiceCloningIntegrationNewCustomizeServiceMapper.getAnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306(phone), (item) -> item.cloudDiskRecord); 
            if ((Buildins.function().length(dataList).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(dataList); 
                if (Buildins.function().hasValue(head.token)) {
                    urlResult = getFileUrlByUserIdCustomizeService.getFileUrlByUserId(head.token); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("地址是什么：")).append(Buildins.function().toString(urlResult)).toString()));
                    if (Buildins.function().hasValue(urlResult)) {
                        content = urlBase64Service.urlBase64(urlResult); 
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("base64长度是：")).append(Buildins.function().toString(Buildins.function().length(content))).toString()));
                        if (Buildins.function().hasValue(content)) {
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("voiceCloningIntegrationNew声音复刻融合接口-用户id:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",用户modelId:")).append(Buildins.function().toString(modelId)).append(Buildins.function().toString(",text：")).append(Buildins.function().toString(text)).append(Buildins.function().toString(",x-curtime：")).append(Buildins.function().toString(timeStr)).append(Buildins.function().toString(",\nX-CheckSum为：")).append(Buildins.function().toString(xCheckSum)).append(Buildins.function().toString("，X-Server-Param为")).append(Buildins.function().toString(baseStr)).toString()));
                            body.text = text; 
                            body.audio = content; 
                            body.sessionId = uuid; 
                            body.uid = GlobalContext.getSessionVariable().currentUser.userId; 

                            voiceCIResult = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfGetVoiceCloningIntegrationStructure>().setUrl(appAddr.getAddr().getOrDefault("speechSynthesisDemo", "") + "/groupaceBwaXq/api/v1/tts/clone/mix").setOpenSsl(appAddr.getAddr().get("speechSynthesisDemo-OpenSSL")).addHeader("appkey", appkey).addHeader("X-Server-Param", baseStr).addHeader("X-Callback-URL", null).addHeader("x-curtime", timeStr).addHeader("x-checksum", xCheckSum).addHeader("modelId", modelId).setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGetVoiceCloningIntegrationStructure.class)).getResult(); 
                            if ((Buildins.function().equals(voiceCIResult.code, "0000000"))) {
                                resultCloudFirstStage = cloudUploadFirstStageCustomizeService.cloudUploadFirstStage(("祝福文件_" + (getTraIdService.getTraId() + ".wav")), base64SizeService.base64Size(voiceCIResult.data.audio), text); 
                                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("第一阶段是什么resultCloudFirstStage：")).append(Buildins.function().toString(resultCloudFirstStage)).toString()));
                                uploadResult = uploadSecondService.uploadSecondStageSelf(voiceCIResult.data.audio, ("祝福文件_" + (getTraIdService.getTraId() + ".wav")), resultCloudFirstStage.rspdata.redirectionUrl, resultCloudFirstStage.rspdata.uploadTaskID); 
                                if (uploadResult) {
                                    if ((Buildins.function().length(resultCloudFirstStage.rspdata.newContentIDList.newContent).compareTo(0L) > 0)) {
                                        result.code = "0"; 
                                        result.msg = "成功"; 
                                        result.data = voiceCIResult.data.audio; 
                                        result.sessionId = voiceCIResult.data.sessionId; 
                                        result.audioId = Buildins.function().get(resultCloudFirstStage.rspdata.newContentIDList.newContent, 0L).contentID; 

                                    } else {
                                        result.code = "1"; 
                                        result.msg = "上传云盘数据为空！"; 

                                    } 

                                } else {
                                    result.code = "1"; 
                                    result.msg = "上传云盘失败！"; 

                                } 

                            } else {
                                result.code = "1"; 
                                result.msg = voiceCIResult.errorMessage; 
                                result.sessionId = uuid; 

                            } 

                        } else {
                            result.code = "1"; 
                            result.msg = "合成失败！"; 

                        } 

                    } else {
                        result.code = "1"; 
                        result.msg = "获取云盘地址失败！"; 

                    } 

                } else {
                    result.code = "1"; 
                    result.msg = "云盘token为空，请重新授权！"; 

                } 

            } else {
                result.code = "1"; 
                result.msg = "云盘信息为空，请重新授权！"; 

            } 

        } else {
            result.code = "1"; 
            result.msg = "云盘token失效，请重新授权！"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("voiceCloningIntegrationNew-用户id:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",声音复刻融合接口结果code：")).append(Buildins.function().toString(result.code)).append(Buildins.function().toString(",msg：")).append(Buildins.function().toString(result.msg)).append(Buildins.function().toString("，data：")).append(Buildins.function().toString(Buildins.function().length(result.data))).append(Buildins.function().toString("，sesssionId：")).append(Buildins.function().toString(result.sessionId)).append(Buildins.function().toString("，audioId：")).append(Buildins.function().toString(result.audioId)).toString()));
        return result;
    } 

}
