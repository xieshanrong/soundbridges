package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CatalogRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.ApiReturnOfPcUploadFileRequestStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.PcUploadFileRequestBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.UploadContentInfoStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.UploadContentListStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.UploadFileRequestOriginalDataStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.SignService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.repository.CloudUploadFirstStageCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.netease.codewave.nasl.java.definition.error.InterfaceError; 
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
public class CloudUploadFirstStageCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CloudUploadFirstStageCustomizeServiceMapper cloudUploadFirstStageCustomizeServiceMapper;

    @Autowired
    private NewCreateCatalogCustomizeService newCreateCatalogCustomizeService;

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

    public ApiReturnOfPcUploadFileRequestStructure cloudUploadFirstStage(String contentName, String contentSize, String contentDesc) {
        LambdaParamWrapper<PcUploadFileRequestBodyStructure> body = new LambdaParamWrapper<>(new PcUploadFileRequestBodyStructure());
        LambdaParamWrapper<String> traceId = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> timeStr = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> apid = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        String appkey = "";
        String sign = "";
        String bodystr = "";
        UploadFileRequestOriginalDataStructure originalData = new UploadFileRequestOriginalDataStructure();
        String cloudAppid = "";
        String cloudAppSecret = "";
        String accesstoken = "";
        String userId = "";
        String channelId = "";
        UploadContentInfoStructure content = new UploadContentInfoStructure();
        List<UploadContentInfoStructure> contentList = new ArrayList<>();
        UploadContentListStructure uploadContentList = new UploadContentListStructure();
        List<AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185> recordList = new ArrayList<>();
        AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185 headRecord = new AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185();
        CatalogRecordsEntity rsp = new CatalogRecordsEntity();
        String daytime = "";
        Object uploadRsp = new Object();
        ApiReturnOfPcUploadFileRequestStructure result = new ApiReturnOfPcUploadFileRequestStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("上传第一阶段全局变量：")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser)).toString()));
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        recordList = Buildins.function().listTransform(cloudUploadFirstStageCustomizeServiceMapper.getAnonymousStructure_8D570B91F379C315936BA649AD1B5688(userId), (item) -> item.cloudDiskRecord); 
        if ((Buildins.function().length(recordList).compareTo(0L) > 0)) {
            headRecord = Buildins.function().listHead(recordList); 
            daytime = new StringBuilder().append(Buildins.function().toString(Buildins.function().currDate("global"))).toString(); 
            accesstoken = headRecord.token; 
            rsp = newCreateCatalogCustomizeService.newCreateCatalog("我的语料库", daytime, userId, accesstoken); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("上传云盘第一阶段目录查询返回：")).append(Buildins.function().toString(JacksonUtils.toJson(rsp))).toString()));
            appid.param = naslConfigurationComponent.getCustomConfig("messageAppID"); 
            apid.param = naslConfigurationComponent.getCustomConfig("messageApid"); 
            appkey = naslConfigurationComponent.getCustomConfig("messageAppKey"); 
            cloudAppid = naslConfigurationComponent.getCustomConfig("cloudDiskAppid"); 
            cloudAppSecret = naslConfigurationComponent.getCustomConfig("cloudDiskAppSecret"); 
            channelId = naslConfigurationComponent.getCustomConfig("cloudDiskChannelId"); 
            timeStr.param = timestampService.timestamp(); 
            traceId.param = getTraIdService.getTraId(); 
            content.contentName = contentName; 
            content.contentDesc = contentDesc; 
            content.comlexFlag = 0L; 
            content.contentSize = Buildins.function().convert(contentSize, Long.class); 

            Buildins.function().add(contentList, content);
            uploadContentList.uploadContentInfo = contentList; 

            originalData.appid = cloudAppid; 
            originalData.secretkey = cloudAppSecret; 
            originalData.accesstoken = accesstoken; 
            originalData.deviceid = userId; 
            originalData.channelid = channelId; 
            originalData.uploadContentList = uploadContentList; 
            originalData.parentCatalogID = rsp.catalogId; 
            originalData.newCatalogName = daytime; 
            originalData.totalSize = Buildins.function().convert(contentSize, Long.class); 

            bodystr = JacksonUtils.toJson(originalData); 
            sign = signService.sign(traceId.param, timeStr.param, bodystr, appid.param, appkey); 
            body.param.originalData = originalData; 
            body.param.sign = sign; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("上传云盘第一阶段userid为")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，traceid为：")).append(Buildins.function().toString(traceId.param)).append(Buildins.function().toString("，originalData：")).append(Buildins.function().toString(bodystr)).toString()));
            uploadRsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfPcUploadFileRequestStructure>().setUrl(appAddr.getAddr().getOrDefault("cloudDiskAbility", "") + "/api/exec/cloud/service").setOpenSsl(appAddr.getAddr().get("cloudDiskAbility-OpenSSL")).addHeader("traceId", traceId.param).addHeader("timestamp", timeStr.param).addHeader("apId", apid.param).addHeader("appId", appid.param).addHeader("apiCode", "pcUploadFileRequest").addHeader("apiVersion", "1").setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfPcUploadFileRequestStructure.class)).getResult(), true, null); 
{
                Object _it0 = uploadRsp;
                if (_it0 instanceof ApiReturnOfPcUploadFileRequestStructure) {
                    result = (ApiReturnOfPcUploadFileRequestStructure) uploadRsp; 
                } else if (_it0 instanceof InterfaceError) {
                    result.resultCode = "-1"; 
                    result.desc = "云盘上传失败，请稍后重试"; 

                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("上传云盘第一阶段userid为")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，traceid为：")).append(Buildins.function().toString(traceId.param)).append(Buildins.function().toString("，返回：")).append(Buildins.function().toString(JacksonUtils.toJson(((InterfaceError) uploadRsp).responseBody))).toString()));
                } else {
                } 

            } 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("上传云盘第一阶段userid为")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，traceid为：")).append(Buildins.function().toString(traceId.param)).append(Buildins.function().toString("，返回：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        } else {
        } 

        return result;
    } 

}
