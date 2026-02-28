package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfNewCallTokenStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.NewCallTokenBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.SignService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.HashMap; 
import java.util.Map; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class NewCallTokenCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private SignService signService;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfNewCallTokenStructure newCallToken() {
        NewCallTokenBodyStructure body = new NewCallTokenBodyStructure();
        Map<String, String> map = new HashMap<>();
        String traceId = "";
        String timestr = "";
        String sign = "";
        String apid = "";
        String appid = "";
        String appkey = "";
        String bodyStr = "";
        ApiReturnOfNewCallTokenStructure result = new ApiReturnOfNewCallTokenStructure();
        apid = naslConfigurationComponent.getCustomConfig("newCallApId"); 
        appid = naslConfigurationComponent.getCustomConfig("newCallAppId"); 
        appkey = naslConfigurationComponent.getCustomConfig("newCallAppKey"); 
        traceId = getTraIdService.getTraId(); 
        timestr = timestampService.timestamp(); 
        bodyStr = JacksonUtils.toJson(map); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("看看bodyStr：")).append(Buildins.function().toString(bodyStr)).toString()));
        sign = signService.sign(traceId, timestr, bodyStr, appid, appkey); 
        body.originalData = map; 
        body.sign = sign; 

        result = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfNewCallTokenStructure>().setUrl(appAddr.getAddr().getOrDefault("AtomicCapabilities", "") + "/api/exec/newCall").setOpenSsl(appAddr.getAddr().get("AtomicCapabilities-OpenSSL")).addHeader("traceId", traceId).addHeader("timestamp", timestr).addHeader("apId", apid).addHeader("appId", appid).addHeader("apiCode", "/getToken").addHeader("apiVersion", "1").setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfNewCallTokenStructure.class)).getResult(); 
        return result;
    } 

}
