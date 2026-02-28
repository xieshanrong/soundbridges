package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.AccessTokenOriginalDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.ApiReturnOfGetAccessTokenStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.GetAccessTokenBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.SignService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.repository.UploadTokenCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class UploadTokenCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private UploadTokenCustomizeServiceMapper uploadTokenCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private SignService signService;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfGetAccessTokenStructure uploadToken(String userid) {
        String appid = "";
        String apid = "";
        String appkey = "";
        String timeStr = "";
        String traceId = "";
        String sign = "";
        GetAccessTokenBodyStructure body = new GetAccessTokenBodyStructure();
        String bodystr = "";
        List<AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A> recordList = new ArrayList<>();
        String uuid = "";
        AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A head = new AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A();
        AccessTokenOriginalDataStructure originalData = new AccessTokenOriginalDataStructure();
        ApiReturnOfGetAccessTokenStructure result = new ApiReturnOfGetAccessTokenStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("获取云盘token的userid为：")).append(Buildins.function().toString(userid)).toString()));
        if (Buildins.function().hasValue(userid)) {
            recordList = uploadTokenCustomizeServiceMapper.getAnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A(userid); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("获取云盘token的userid为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，查询到的记录为：")).append(Buildins.function().toString(JacksonUtils.toJson(recordList))).toString()));
            if ((Buildins.function().length(recordList).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(recordList); 
                uuid = head.cloudDiskRecord.uuid; 
                appid = naslConfigurationComponent.getCustomConfig("messageAppID"); 
                apid = naslConfigurationComponent.getCustomConfig("messageApid"); 
                appkey = naslConfigurationComponent.getCustomConfig("messageAppKey"); 
                timeStr = timestampService.timestamp(); 
                traceId = getTraIdService.getTraId(); 
                originalData.uuid = uuid; 

                bodystr = JacksonUtils.toJson(originalData); 
                sign = signService.sign(traceId, timeStr, bodystr, appid, appkey); 
                body.sign = sign; 
                body.originalData = originalData; 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("获取云盘token的traceid为：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("，timeStr:")).append(Buildins.function().toString(timeStr)).append(Buildins.function().toString(",apid为：")).append(Buildins.function().toString(apid)).append(Buildins.function().toString("，appid为：")).append(Buildins.function().toString(appid)).append(Buildins.function().toString("，bodyStr为：")).append(Buildins.function().toString(bodystr)).append(Buildins.function().toString("，入参为：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
                result = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfGetAccessTokenStructure>().setUrl(appAddr.getAddr().getOrDefault("cloudDiskAbility", "") + "/api/exec/cloud/service").setOpenSsl(appAddr.getAddr().get("cloudDiskAbility-OpenSSL")).addHeader("traceId", traceId).addHeader("timestamp", timeStr).addHeader("apId", apid).addHeader("appId", appid).addHeader("apiCode", "getAccessToken").addHeader("apiVersion", "1").setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGetAccessTokenStructure.class)).getResult(); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("获取云盘token的traceid为：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("，返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
            } else {
            } 

        } else {
        } 

        return result;
    } 

}
