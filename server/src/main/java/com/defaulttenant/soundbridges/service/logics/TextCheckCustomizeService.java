package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.ApiReturnOfTextCheckStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.TextChecOriginalDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.TextCheckBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.SignService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.netease.codewave.nasl.java.definition.error.InterfaceError; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class TextCheckCustomizeService {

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

    public ApiReturnOfTextCheckStructure textCheck(String content) {
        LambdaParamWrapper<TextCheckBodyStructure> body = new LambdaParamWrapper<>(new TextCheckBodyStructure());
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> apid = new LambdaParamWrapper<>("");
        String appkey = "";
        LambdaParamWrapper<String> traceId = new LambdaParamWrapper<>("");
        String bodyStr = "";
        TextChecOriginalDataStructure originalData = new TextChecOriginalDataStructure();
        LambdaParamWrapper<String> timeStr = new LambdaParamWrapper<>("");
        Object rsp = new Object();
        String userid = "";
        ApiReturnOfTextCheckStructure result = new ApiReturnOfTextCheckStructure();
        if (Buildins.function().hasValue(content)) {
        } else {
            return result;
        } 

        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        appid.param = naslConfigurationComponent.getCustomConfig("textAppId"); 
        apid.param = naslConfigurationComponent.getCustomConfig("textApId"); 
        appkey = naslConfigurationComponent.getCustomConfig("textAppKey"); 
        traceId.param = getTraIdService.getTraId(); 
        timeStr.param = timestampService.timestamp(); 
        originalData.msgId = traceId.param; 
        originalData.content = content; 

        bodyStr = JacksonUtils.toJson(originalData); 
        body.param.originalData = originalData; 
        body.param.sign = signService.sign(traceId.param, timeStr.param, bodyStr, appid.param, appkey); 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("内容安全审核，用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，traceId为：")).append(Buildins.function().toString(traceId.param)).append(Buildins.function().toString("，appid为：")).append(Buildins.function().toString(appid.param)).append(Buildins.function().toString("，入参为：")).append(Buildins.function().toString(JacksonUtils.toJson(body.param))).toString()));
        rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfTextCheckStructure>().setUrl(appAddr.getAddr().getOrDefault("abilityProduct", "") + "/api/exec/content/control/generic").setOpenSsl(appAddr.getAddr().get("abilityProduct-OpenSSL")).addHeader("traceId", traceId.param).addHeader("timestamp", timeStr.param).addHeader("apId", apid.param).addHeader("appId", appid.param).addHeader("apiCode", "text_check").addHeader("apiVersion", "1").setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfTextCheckStructure.class)).getResult(), true, null); 
{
            Object _it0 = rsp;
            if (_it0 instanceof ApiReturnOfTextCheckStructure) {
                result = (ApiReturnOfTextCheckStructure) rsp; 
            } else if (_it0 instanceof InterfaceError) {
                result.resultCode = "400"; 
                result.desc = ((InterfaceError) rsp).responseBody; 

            } else {
            } 

        } 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("内容安全审核，用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，traceId为：")).append(Buildins.function().toString(traceId.param)).append(Buildins.function().toString("，返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
