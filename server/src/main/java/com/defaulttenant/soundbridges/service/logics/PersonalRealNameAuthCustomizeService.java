package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.domain.structure.UserAuthStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfGetCertificatePersonStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.CertificatePersonOriginalDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.GetCertificatePersonBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.EncodeAes5GService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.SignService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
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
public class PersonalRealNameAuthCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private EncodeAes5GService encodeAes5GService;

    @Autowired
    private AesDecService aesDecService;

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

    public UserAuthStructure personalRealNameAuth(UserEnrollmentEntity userData) {
        LambdaParamWrapper<String> apid = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        String appkey = "";
        LambdaParamWrapper<String> traceId = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> timestr = new LambdaParamWrapper<>("");
        String sign = "";
        LambdaParamWrapper<GetCertificatePersonBodyStructure> body = new LambdaParamWrapper<>(new GetCertificatePersonBodyStructure());
        CertificatePersonOriginalDataStructure originalData = new CertificatePersonOriginalDataStructure();
        String originalStr = "";
        Object rsp = new Object();
        String userName = "";
        String userPhone = "";
        String userIdNumber = "";
        UserAuthStructure result = new UserAuthStructure();
        if (Buildins.function().hasValue(userData.userName, userData.userPhone, userData.userIdNumber)) {
            userName = encodeAes5GService.encodeAes5G(aesDecService.aesDec(userData.userName), naslConfigurationComponent.getCustomConfig("messageAppKey")); 
            userPhone = encodeAes5GService.encodeAes5G(aesDecService.aesDec(userData.userPhone), naslConfigurationComponent.getCustomConfig("messageAppKey")); 
            userIdNumber = aesDecService.aesDec(userData.userIdNumber); 
            if ((Buildins.function().length(userIdNumber).compareTo(18L) > 0)) {
                userIdNumber = Buildins.function().subString(userIdNumber, 0L, 19L); 
            } else {
            } 

            userIdNumber = encodeAes5GService.encodeAes5G(userIdNumber, naslConfigurationComponent.getCustomConfig("messageAppKey")); 
            apid.param = naslConfigurationComponent.getCustomConfig("messageApid"); 
            appid.param = naslConfigurationComponent.getCustomConfig("messageAppID"); 
            appkey = naslConfigurationComponent.getCustomConfig("messageAppKey"); 
            traceId.param = getTraIdService.getTraId(); 
            timestr.param = timestampService.timestamp(); 
            originalData.identifyCardNO = userIdNumber; 
            originalData.name = userName; 
            originalData.phoneNo = userPhone; 

            originalStr = JacksonUtils.toJson(originalData); 
            sign = signService.sign(traceId.param, timestr.param, originalStr, appid.param, appkey); 
            body.param.originalData = originalData; 
            body.param.sign = sign; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用personalRealNameAuth接口入参：tranceId：")).append(Buildins.function().toString(traceId.param)).append(Buildins.function().toString("，timestamp：")).append(Buildins.function().toString(timestr.param)).append(Buildins.function().toString("，apid：")).append(Buildins.function().toString(apid.param)).append(Buildins.function().toString("，appId：")).append(Buildins.function().toString(appid.param)).append(Buildins.function().toString("，body：")).append(Buildins.function().toString(body.param)).toString()));
            rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfGetCertificatePersonStructure>().setUrl(appAddr.getAddr().getOrDefault("AtomicCapabilities", "") + "/api/exec/cert/signature").setOpenSsl(appAddr.getAddr().get("AtomicCapabilities-OpenSSL")).addHeader("traceId", traceId.param).addHeader("timestamp", timestr.param).addHeader("apId", apid.param).addHeader("appId", appid.param).addHeader("apiCode", "certificatePerson").addHeader("apiVersion", "1").setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGetCertificatePersonStructure.class)).getResult(), true, null); 
{
                Object _it0 = rsp;
                if (_it0 instanceof ApiReturnOfGetCertificatePersonStructure) {
                    result.data = (ApiReturnOfGetCertificatePersonStructure) rsp; 
                    result.code = "0"; 
                    result.msg = "请求成功"; 

                } else if (_it0 instanceof InterfaceError) {
                    result.data = JacksonUtils.fromJson(((InterfaceError) rsp).responseBody, ApiReturnOfGetCertificatePersonStructure.class); 
                    result.code = "1"; 
                    result.msg = "请求失败"; 

                } else {
                } 

            } 
        } else {
            result.code = "1"; 
            result.msg = "必要参数不能为空"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用personalRealNameAuth回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
