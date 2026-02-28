package com.defaulttenant.soundbridges.service.logics; 

import com.cola.backendTracking.api.LogApi; 
import com.cola.backendTracking.model.LogParam; 
import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CatalogRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.BackendLogParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AA88E787C051FE2AABF408DA03B3B8A9; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.ApiReturnOfFileCreateStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.FileCreateBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.repository.NewCloudUploadFirstStageCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.interceptor.annotation.HttpResponseAround; 
import com.netease.codewave.nasl.java.definition.error.InterfaceError; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import java.util.ArrayList; 
import java.util.List; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class NewCloudUploadFirstStageCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private NewCloudUploadFirstStageCustomizeServiceMapper newCloudUploadFirstStageCustomizeServiceMapper;

    @Autowired
    private NewCreateCatalogCustomizeService newCreateCatalogCustomizeService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private LogApi logApi;

    @HttpResponseAround
    public ApiReturnOfFileCreateStructure newCloudUploadFirstStage(String contentName, String contentSize, String contentDesc) {
        LambdaParamWrapper<FileCreateBodyStructure> body = new LambdaParamWrapper<>(new FileCreateBodyStructure());
        String timeStr = "";
        LambdaParamWrapper<String> cloudAppid = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> cloudAppSecret = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> accesstoken = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> userId = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> channelId = new LambdaParamWrapper<>("");
        List<AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185> recordList = new ArrayList<>();
        AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185 headRecord = new AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185();
        CatalogRecordsEntity rsp = new CatalogRecordsEntity();
        String daytime = "";
        Object fileRsp = new Object();
        String reqTime = "";
        BackendLogParamStructure backendLogParam = new BackendLogParamStructure();
        LogParam logParam = new LogParam();
        List<AnonymousStructure_AA88E787C051FE2AABF408DA03B3B8A9> lCAPUserInfo = new ArrayList<>();
        String userPhone = "";
        ApiReturnOfFileCreateStructure result = new ApiReturnOfFileCreateStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("上传第一阶段全局变量：")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser)).toString()));
        reqTime = timestampService.timestamp(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("上传第一阶段请求时间戳：")).append(Buildins.function().toString(reqTime)).toString()));
        userId.param = GlobalContext.getSessionVariable().currentUser.userId; 
        recordList = Buildins.function().listTransform(newCloudUploadFirstStageCustomizeServiceMapper.getAnonymousStructure_8D570B91F379C315936BA649AD1B5688(userId.param), (item) -> item.cloudDiskRecord); 
        if ((Buildins.function().length(recordList).compareTo(0L) > 0)) {
            headRecord = Buildins.function().listHead(recordList); 
            daytime = new StringBuilder().append(Buildins.function().toString(Buildins.function().currDate("global"))).toString(); 
            accesstoken.param = headRecord.token; 
            rsp = newCreateCatalogCustomizeService.newCreateCatalog("我的语料库", daytime, userId.param, accesstoken.param); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("上传云盘第一阶段目录查询返回：")).append(Buildins.function().toString(JacksonUtils.toJson(rsp))).toString()));
            cloudAppid.param = naslConfigurationComponent.getCustomConfig("cloudDiskAppid"); 
            cloudAppSecret.param = naslConfigurationComponent.getCustomConfig("cloudDiskAppSecret"); 
            channelId.param = naslConfigurationComponent.getCustomConfig("cloudDiskChannelId"); 
            body.param.size = contentSize; 
            body.param.name = contentName; 
            body.param.parentFileId = rsp.catalogId; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("新云盘接口入参：")).append(Buildins.function().toString(JacksonUtils.toJson(body.param))).toString()));
            fileRsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfFileCreateStructure>().setUrl(appAddr.getAddr().getOrDefault("cloudDriveCapability", "") + "/richlifeApp/personalSaas/file/create").setOpenSsl(appAddr.getAddr().get("cloudDriveCapability-OpenSSL")).addHeader("appId", cloudAppid.param).addHeader("secretKey", cloudAppSecret.param).addHeader("accessToken", accesstoken.param).addHeader("deviceid", userId.param).addHeader("channelId", channelId.param).setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfFileCreateStructure.class)).getResult(), true, null); 
{
                Object _it0 = fileRsp;
                if (_it0 instanceof ApiReturnOfFileCreateStructure) {
                    result = (ApiReturnOfFileCreateStructure) fileRsp; 
                } else if (_it0 instanceof InterfaceError) {
                    result = JacksonUtils.fromJson(((InterfaceError) fileRsp).responseBody, ApiReturnOfFileCreateStructure.class); 
                } else {
                } 

            } 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("新云盘接口返回：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString("新云盘接口：埋点开始---------------------------"));
        lCAPUserInfo = newCloudUploadFirstStageCustomizeServiceMapper.getAnonymousStructure_AA88E787C051FE2AABF408DA03B3B8A9(userId.param); 
        if ((Buildins.function().length(lCAPUserInfo).compareTo(0L) > 0)) {
            userPhone = aesDecService.aesDec(Buildins.function().get(lCAPUserInfo, 0L).lCAPUser.phone); 
        } else {
            userPhone = "15087676621"; 
        } 

        backendLogParam.logTime = Buildins.function().fromString(timestampService.timestamp(), Long.class); 
        backendLogParam.reqMethod = GlobalContext.getSessionVariable().httpRequest.requestMethod; 
        backendLogParam.reqPath = "/api/lcplogics/newCloudUploadFirstStage"; 
        backendLogParam.url = GlobalContext.getSessionVariable().httpRequest.requestURL; 
        backendLogParam.traceId = HttpRequestHandler.getCookie("authorization").value; 
        backendLogParam.responseTime = (Buildins.function().fromString(timestampService.timestamp(), Long.class) - Buildins.function().fromString(reqTime, Long.class)); 
        backendLogParam.statusCode = GlobalContext.getSessionVariable().httpResponse.status; 
        backendLogParam.serviceName = "云盘服务"; 
        backendLogParam.errorCode = "0"; 
        backendLogParam.userUniqueId = userPhone; 
        backendLogParam.eventDataStr = GlobalContext.getSessionVariable().httpRequest.body; 
        backendLogParam.clientIp = GlobalContext.getSessionVariable().httpRequest.remoteIp; 

        logParam.event = "cloudUpload"; 
        logParam.eventName = "云盘上传"; 
        logParam.clientIp = backendLogParam.clientIp; 
        logParam.reqMethod = backendLogParam.reqMethod; 
        logParam.reqPath = backendLogParam.reqPath; 
        logParam.url = backendLogParam.url; 
        logParam.protocol = backendLogParam.protocol; 
        logParam.traceId = backendLogParam.traceId; 
        logParam.responseTime = backendLogParam.responseTime; 
        logParam.statusCode = LogicCallUtils.toDependenceType((backendLogParam.statusCode)); 

        logParam.serviceName = backendLogParam.serviceName; 
        logParam.errorCode = backendLogParam.errorCode; 
        logParam.userUniqueId = backendLogParam.userUniqueId; 
        logParam.userUniqueIdType = backendLogParam.userUniqueIdType; 
        logParam.eventDataStr = backendLogParam.eventDataStr; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("新云盘接口：埋点参数logParam是--")).append(Buildins.function().toString(logParam)).toString()));
        logApi.log(logParam);
        LCAP_LOGGER.info(Buildins.function().toString("新云盘接口：埋点结束---------------------------"));
        return result;
    } 

}
