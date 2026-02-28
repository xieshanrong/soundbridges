package com.defaulttenant.soundbridges.service.logics; 

import com.cola.backendTracking.api.LogApi; 
import com.cola.backendTracking.model.LogParam; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.BackendLogParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AA88E787C051FE2AABF408DA03B3B8A9; 
import com.defaulttenant.soundbridges.javalogic.AesDecFrontService; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.repository.GetVerifyNewCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.interceptor.annotation.HttpResponseAround; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import com.pernode.verify.api.Controller.VerifyController; 
import com.pernode.verify.api.domain.VerificationResult; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetVerifyNewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private AesDecFrontService aesDecFrontService;

    @Autowired
    private VerifyController verifyController;

    @Autowired
    private GetVerifyNewCustomizeServiceMapper getVerifyNewCustomizeServiceMapper;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private LogApi logApi;

    @HttpResponseAround
    public VerificationResult getVerifyNew(String name, String idNumber) {
        String decName = "";
        String decIdNumber = "";
        String reqTime = "";
        BackendLogParamStructure backendLogParam = new BackendLogParamStructure();
        LogParam logParam = new LogParam();
        List<AnonymousStructure_AA88E787C051FE2AABF408DA03B3B8A9> lCAPUserInfo = new ArrayList<>();
        String userPhone = "";
        VerificationResult result = new VerificationResult();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getVerifyNew入参name：")).append(Buildins.function().toString(name)).append(Buildins.function().toString("，idNumber：")).append(Buildins.function().toString(idNumber)).toString()));
        reqTime = timestampService.timestamp(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("新残联身份验证接口时间戳：")).append(Buildins.function().toString(reqTime)).toString()));
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("新残联身份验证接口：httpRequest是--")).append(Buildins.function().toString(GlobalContext.getSessionVariable().httpRequest)).append(Buildins.function().toString("，httpResponse是--")).append(Buildins.function().toString(GlobalContext.getSessionVariable().httpResponse)).toString()));
        decName = aesDecFrontService.aesDecFront(name); 
        decIdNumber = aesDecFrontService.aesDecFront(idNumber); 
        if ((Buildins.function().length(decIdNumber).compareTo(18L) > 0)) {
            decIdNumber = Buildins.function().subString(decIdNumber, 0L, 18L); 
        } else {
        } 

        result = verifyController.verifyDisabledPerson(decName, decIdNumber); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getVerifyNew回参：")).append(Buildins.function().toString(result)).toString()));
        LCAP_LOGGER.info(Buildins.function().toString("新残联身份验证接口：埋点开始---------------------------"));
        lCAPUserInfo = getVerifyNewCustomizeServiceMapper.getAnonymousStructure_AA88E787C051FE2AABF408DA03B3B8A9(GlobalContext.getSessionVariable().currentUser); 
        if ((Buildins.function().length(lCAPUserInfo).compareTo(0L) > 0)) {
            userPhone = aesDecService.aesDec(Buildins.function().get(lCAPUserInfo, 0L).lCAPUser.phone); 
        } else {
            userPhone = "15087676621"; 
        } 

        backendLogParam.logTime = Buildins.function().fromString(timestampService.timestamp(), Long.class); 
        backendLogParam.reqMethod = GlobalContext.getSessionVariable().httpRequest.requestMethod; 
        backendLogParam.reqPath = "/api/lcplogics/getVerifyNew"; 
        backendLogParam.url = GlobalContext.getSessionVariable().httpRequest.requestURL; 
        backendLogParam.traceId = HttpRequestHandler.getCookie("authorization").value; 
        backendLogParam.responseTime = (Buildins.function().fromString(timestampService.timestamp(), Long.class) - Buildins.function().fromString(reqTime, Long.class)); 
        backendLogParam.statusCode = GlobalContext.getSessionVariable().httpResponse.status; 
        backendLogParam.serviceName = "认证服务"; 
        backendLogParam.errorCode = "0"; 
        backendLogParam.userUniqueId = userPhone; 
        backendLogParam.clientIp = GlobalContext.getSessionVariable().httpRequest.remoteIp; 
        backendLogParam.eventDataStr = GlobalContext.getSessionVariable().httpRequest.body; 

        logParam.reqMethod = backendLogParam.reqMethod; 
        logParam.reqPath = backendLogParam.reqPath; 
        logParam.url = backendLogParam.url; 
        logParam.protocol = backendLogParam.protocol; 
        logParam.traceId = backendLogParam.traceId; 
        logParam.statusCode = LogicCallUtils.toDependenceType((backendLogParam.statusCode)); 

        logParam.serviceName = backendLogParam.serviceName; 
        logParam.errorCode = backendLogParam.errorCode; 
        logParam.userUniqueId = backendLogParam.userUniqueId; 
        logParam.userUniqueIdType = backendLogParam.userUniqueIdType; 
        logParam.eventDataStr = backendLogParam.eventDataStr; 
        logParam.responseTime = backendLogParam.responseTime; 
        logParam.clientIp = backendLogParam.clientIp; 
        logParam.event = "verify"; 
        logParam.eventName = "身份验证"; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("新残联身份接口：埋点参数logParam是--")).append(Buildins.function().toString(logParam)).toString()));
        logApi.log(logParam);
        LCAP_LOGGER.info(Buildins.function().toString("新残联身份接口：埋点结束---------------------------"));
        return result;
    } 

}
