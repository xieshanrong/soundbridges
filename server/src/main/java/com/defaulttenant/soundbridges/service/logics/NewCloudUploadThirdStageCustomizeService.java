package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.ApiReturnOfFileCompleteStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.FileCompleteBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.repository.NewCloudUploadThirdStageCustomizeServiceMapper; 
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
public class NewCloudUploadThirdStageCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NewCloudUploadThirdStageCustomizeServiceMapper newCloudUploadThirdStageCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfFileCompleteStructure newCloudUploadThirdStage(String fileId, String uploadId, String contentHash) {
        LambdaParamWrapper<String> userId = new LambdaParamWrapper<>("");
        List<AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185> recordList = new ArrayList<>();
        LambdaParamWrapper<String> cloudAppid = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> cloudAppSecret = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> channelId = new LambdaParamWrapper<>("");
        AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185 head = new AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185();
        LambdaParamWrapper<FileCompleteBodyStructure> body = new LambdaParamWrapper<>(new FileCompleteBodyStructure());
        LambdaParamWrapper<String> token = new LambdaParamWrapper<>("");
        Object rsp = new Object();
        ApiReturnOfFileCompleteStructure result = new ApiReturnOfFileCompleteStructure();
        userId.param = GlobalContext.getSessionVariable().currentUser.userId; 
        recordList = Buildins.function().listTransform(newCloudUploadThirdStageCustomizeServiceMapper.getAnonymousStructure_8D570B91F379C315936BA649AD1B5688(userId.param), (item) -> item.cloudDiskRecord); 
        if ((Buildins.function().length(recordList).compareTo(0L) > 0)) {
            head = Buildins.function().listHead(recordList); 
            token.param = head.token; 
            cloudAppid.param = naslConfigurationComponent.getCustomConfig("cloudDiskAppid"); 
            cloudAppSecret.param = naslConfigurationComponent.getCustomConfig("cloudDiskAppSecret"); 
            channelId.param = naslConfigurationComponent.getCustomConfig("cloudDiskChannelId"); 
            body.param.contentHash = contentHash; 
            body.param.uploadId = uploadId; 
            body.param.fileId = fileId; 
            body.param.contentHashAlgorithm = "sha256"; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("新云盘上传第三阶段入参：")).append(Buildins.function().toString(JacksonUtils.toJson(body.param))).toString()));
            rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfFileCompleteStructure>().setUrl(appAddr.getAddr().getOrDefault("cloudDriveCapability", "") + "/richlifeApp/personalSaas/file/complete").setOpenSsl(appAddr.getAddr().get("cloudDriveCapability-OpenSSL")).addHeader("appId", cloudAppid.param).addHeader("secretKey", cloudAppSecret.param).addHeader("accessToken", token.param).addHeader("deviceid", userId.param).addHeader("channelId", channelId.param).setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfFileCompleteStructure.class)).getResult(), true, null); 
{
                Object _it0 = rsp;
                if (_it0 instanceof ApiReturnOfFileCompleteStructure) {
                    result = (ApiReturnOfFileCompleteStructure) rsp; 
                } else if (_it0 instanceof InterfaceError) {
                    result = JacksonUtils.fromJson(((InterfaceError) rsp).responseBody, ApiReturnOfFileCompleteStructure.class); 
                } else {
                } 

            } 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("新云盘上传第三阶段返回：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        } else {
        } 

        return result;
    } 

}
