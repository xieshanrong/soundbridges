package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.ApiReturnOfBatchGetDownloadUrlStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.BatchGetDownloadUrlBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.FileBatchGetDownloadUrlItemsStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.repository.GetCloudUrlByContentCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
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
public class GetCloudUrlByContentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetExpireYunPanByUserIdCustomizeService getExpireYunPanByUserIdCustomizeService;

    @Autowired
    private GetCloudUrlByContentCustomizeServiceMapper getCloudUrlByContentCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Resource
    private AppAddrProperties appAddr;

    public String getCloudUrlByContent(String contentId) {
        LambdaParamWrapper<String> userId = new LambdaParamWrapper<>("");
        String expire = "";
        List<CloudDiskRecordEntity> dataList = new ArrayList<>();
        LambdaParamWrapper<String> token = new LambdaParamWrapper<>("");
        List<String> listFileld = new ArrayList<>();
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> secretKey = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> channelId = new LambdaParamWrapper<>("");
        LambdaParamWrapper<BatchGetDownloadUrlBodyStructure> body = new LambdaParamWrapper<>(new BatchGetDownloadUrlBodyStructure());
        List<FileBatchGetDownloadUrlItemsStructure> rsplist = new ArrayList<>();
        Object rsp = new Object();
        String result = "";
        userId.param = GlobalContext.getSessionVariable().currentUser.userId; 
        expire = getExpireYunPanByUserIdCustomizeService.getExpireYunPanByUserId(userId.param); 
        if ((Buildins.function().equals(expire, "1"))) {
            dataList = Buildins.function().listTransform(getCloudUrlByContentCustomizeServiceMapper.getAnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A(userId.param), (item) -> item.cloudDiskRecord); 
            if ((Buildins.function().length(dataList).compareTo(0L) > 0)) {
                token.param = Buildins.function().listHead(dataList).token; 
                Buildins.function().add(listFileld, contentId);
                appid.param = naslConfigurationComponent.getCustomConfig("cloudDiskAppid"); 
                secretKey.param = naslConfigurationComponent.getCustomConfig("cloudDiskAppSecret"); 
                channelId.param = naslConfigurationComponent.getCustomConfig("cloudDiskChannelId"); 
                body.param.fileIds = listFileld; 
                body.param.expireSec = 86400L; 

                rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfBatchGetDownloadUrlStructure>().setUrl(appAddr.getAddr().getOrDefault("cloudDriveCapability", "") + "/richlifeApp/personalSaas/file/batchGetDownloadUrl").setOpenSsl(appAddr.getAddr().get("cloudDriveCapability-OpenSSL")).addHeader("appId", appid.param).addHeader("secretKey", secretKey.param).addHeader("accessToken", token.param).addHeader("deviceid", userId.param).addHeader("channelId", channelId.param).setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfBatchGetDownloadUrlStructure.class)).getResult(), true, null); 
{
                    Object _it0 = rsp;
                    if (_it0 instanceof ApiReturnOfBatchGetDownloadUrlStructure) {
                        if ((Buildins.function().equals(((ApiReturnOfBatchGetDownloadUrlStructure) rsp).code, "0000"))) {
                            rsplist = ((ApiReturnOfBatchGetDownloadUrlStructure) rsp).data.items; 
                            for (Long index = 0L; index < rsplist.size(); index++) {
                                FileBatchGetDownloadUrlItemsStructure item = rsplist.get(index.intValue());
                                if ((Buildins.function().equals(contentId, item.fileId))) {
                                    result = item.url; 
                                    break; 
                                } else {
                                } 

                            } 

                        } else {
                        } 

                    } else if (_it0 instanceof InterfaceError) {
                    } else {
                    } 

                } 
            } else {
            } 

        } else {
        } 

        return result;
    } 

}
