package com.defaulttenant.soundbridges.service.logics; 

import com.cola.backendTracking.api.LogApi; 
import com.cola.backendTracking.model.LogParam; 
import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.BackendLogParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.ApiReturnOfOrderAcceptStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.ContractRootBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.ContractRootHeadStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.OrderAcceptBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter.OrderAcceptContractRootStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.OrderSignService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.interceptor.annotation.HttpResponseAround; 
import com.netease.codewave.nasl.java.definition.error.InterfaceError; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class OrderAcceptCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private OrderSignService orderSignService;

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private LogApi logApi;

    @HttpResponseAround
    public ApiReturnOfOrderAcceptStructure orderAccept(ContractRootBodyStructure contractRootBody, String userid, String channelCode) {
        LambdaParamWrapper<OrderAcceptBodyStructure> body = new LambdaParamWrapper<>(new OrderAcceptBodyStructure());
        ContractRootHeadStructure head = new ContractRootHeadStructure();
        String traceId = "";
        String timeStr = "";
        String apiId = "";
        String rootBodyStr = "";
        String sign = "";
        String key = "";
        OrderAcceptContractRootStructure contractRoot = new OrderAcceptContractRootStructure();
        Object rsp = new Object();
        BackendLogParamStructure backendLogParam = new BackendLogParamStructure();
        String text = "";
        LogParam logParam = new LogParam();
        ApiReturnOfOrderAcceptStructure result = new ApiReturnOfOrderAcceptStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("用户订购：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，请求为：")).append(Buildins.function().toString(JacksonUtils.toJson(contractRootBody))).toString()));
        traceId = getTraIdService.getTraId(); 
        timeStr = timestampService.timestamp(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("订购接口时间戳：")).append(Buildins.function().toString(timeStr)).toString()));
        channelCode = naslConfigurationComponent.getCustomConfig("orderChannelCode"); 
        apiId = naslConfigurationComponent.getCustomConfig("orderApild"); 
        key = naslConfigurationComponent.getCustomConfig("orderPrivateKey"); 
        rootBodyStr = JacksonUtils.toJson(contractRootBody); 
        sign = orderSignService.orderSign(rootBodyStr, traceId, timeStr, key); 
        head.apiId = apiId; 
        head.channelCode = channelCode; 
        head.transactionId = traceId; 
        head.reqTime = timeStr; 
        head.sign = sign; 
        head.version = "1.0"; 

        contractRoot.head = head; 
        contractRoot.body = contractRootBody; 

        body.param.contractRoot = contractRoot; 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward-用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，订购入参为：")).append(Buildins.function().toString(JacksonUtils.toJson(body.param))).toString()));
        rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfOrderAcceptStructure>().setUrl(appAddr.getAddr().getOrDefault("RightsCenter", "") + "/cmpp-api/externalPlus/v4/orderAccept").setOpenSsl(appAddr.getAddr().get("RightsCenter-OpenSSL")).setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfOrderAcceptStructure.class)).getResult(), true, null); 
{
            Object _it0 = rsp;
            if (_it0 instanceof ApiReturnOfOrderAcceptStructure) {
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward-用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，订购返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(((ApiReturnOfOrderAcceptStructure) rsp)))).toString()));
                result = (ApiReturnOfOrderAcceptStructure) rsp; 
            } else if (_it0 instanceof InterfaceError) {
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("taskCompletionReward-用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，订购返回错误为：")).append(Buildins.function().toString(JacksonUtils.toJson(((InterfaceError) _it0)))).toString()));
            } else {
            } 

        } 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("orderAccept-用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，最终返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        LCAP_LOGGER.info(Buildins.function().toString("订购接口：埋点开始---------------------------"));
        backendLogParam.logTime = Buildins.function().fromString(timestampService.timestamp(), Long.class); 
        backendLogParam.reqPath = "/api/lcplogics/orderAccept"; 
        backendLogParam.traceId = HttpRequestHandler.getCookie("authorization").value; 
        backendLogParam.responseTime = (Buildins.function().fromString(timestampService.timestamp(), Long.class) - Buildins.function().fromString(timeStr, Long.class)); 
        backendLogParam.statusCode = GlobalContext.getSessionVariable().httpResponse.status; 
        backendLogParam.serviceName = "领取服务"; 
        backendLogParam.errorCode = Buildins.function().toString(result.contractRoot.body.resultCode); 
        backendLogParam.userUniqueId = contractRootBody.phone; 
        backendLogParam.url = GlobalContext.getSessionVariable().httpRequest.requestURL; 
        backendLogParam.reqMethod = GlobalContext.getSessionVariable().httpRequest.requestMethod; 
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
        logParam.event = "orderAccept"; 
        logParam.eventName = "订购"; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("订购接口：埋点参数logParam是--")).append(Buildins.function().toString(logParam)).toString()));
        logApi.log(logParam);
        LCAP_LOGGER.info(Buildins.function().toString("订购接口：埋点结束---------------------------"));
        return result;
    } 

}
