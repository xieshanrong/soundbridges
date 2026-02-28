package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.ApiReturnOfBatchGetDownloadUrlStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.BatchGetDownloadUrlBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.FileBatchGetDownloadUrlItemsStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.service.entities.FileUploadRecordEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.netease.codewave.nasl.java.definition.error.InterfaceError; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class LatestFileBatchDownloadUrlCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private FileUploadRecordEntityService fileUploadRecordEntityService;

    public void latestFileBatchDownloadUrl(List<FileUploadRecordEntity> list, String token, String userID) {
        LambdaParamWrapper<String> tokenWrapper = new LambdaParamWrapper<>(token);
        LambdaParamWrapper<String> userIDWrapper = new LambdaParamWrapper<>(userID);
        LambdaParamWrapper<BatchGetDownloadUrlBodyStructure> body = new LambdaParamWrapper<>(new BatchGetDownloadUrlBodyStructure());
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> secretKey = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> channelId = new LambdaParamWrapper<>("");
        Object rsp = new Object();
        List<String> listFileId = new ArrayList<>();
        List<FileBatchGetDownloadUrlItemsStructure> rsplist = new ArrayList<>();
        FileUploadRecordEntity find = new FileUploadRecordEntity();
        List<FileUploadRecordEntity> updateList = new ArrayList<>();
        for (Long index = 0L; index < list.size(); index++) {
            FileUploadRecordEntity item = list.get(index.intValue());
            Buildins.function().add(listFileId, item.contentId);
        } 

        appid.param = naslConfigurationComponent.getCustomConfig("cloudDiskAppid"); 
        secretKey.param = naslConfigurationComponent.getCustomConfig("cloudDiskAppSecret"); 
        channelId.param = naslConfigurationComponent.getCustomConfig("cloudDiskChannelId"); 
        body.param.fileIds = listFileId; 
        body.param.expireSec = 86400L; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("批量下载用户为：")).append(Buildins.function().toString(userIDWrapper.param)).append(Buildins.function().toString("，请求参数为：")).append(Buildins.function().toString(JacksonUtils.toJson(body.param))).toString()));
        rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfBatchGetDownloadUrlStructure>().setUrl(appAddr.getAddr().getOrDefault("cloudDriveCapability", "") + "/richlifeApp/personalSaas/file/batchGetDownloadUrl").setOpenSsl(appAddr.getAddr().get("cloudDriveCapability-OpenSSL")).addHeader("appId", appid.param).addHeader("secretKey", secretKey.param).addHeader("accessToken", tokenWrapper.param).addHeader("deviceid", userIDWrapper.param).addHeader("channelId", channelId.param).setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfBatchGetDownloadUrlStructure.class)).getResult(), true, null); 
{
            Object _it0 = rsp;
            if (_it0 instanceof ApiReturnOfBatchGetDownloadUrlStructure) {
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("批量下载用户为：")).append(Buildins.function().toString(userIDWrapper.param)).append(Buildins.function().toString("，请求返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(((ApiReturnOfBatchGetDownloadUrlStructure) rsp)))).toString()));
                if ((Buildins.function().equals(((ApiReturnOfBatchGetDownloadUrlStructure) rsp).code, "0000"))) {
                    rsplist = ((ApiReturnOfBatchGetDownloadUrlStructure) rsp).data.items; 
                    for (Long index = 0L; index < rsplist.size(); index++) {
                        LambdaParamWrapper<FileBatchGetDownloadUrlItemsStructure> item = new LambdaParamWrapper<>(rsplist.get(index.intValue()));
                        find = Buildins.function().listFind(list, (item1) -> (Buildins.function().equals(item1.contentId, item.param.fileId))); 
                        if (Buildins.function().hasValue(find)) {
                            find.fileUrl = item.param.url; 
                            Buildins.function().add(updateList, Buildins.function().clone(find));
                        } else {
                        } 

                    } 

                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("看下updateList：")).append(Buildins.function().toString(updateList)).toString()));
                    if ((Buildins.function().length(updateList).compareTo(0L) > 0)) {
                        fileUploadRecordEntityService.batchUpdate(updateList, Arrays.asList("id", "updatedTime", "fileUrl"));
                    } else {
                    } 

                } else {
                } 

            } else if (_it0 instanceof InterfaceError) {
                LCAP_LOGGER.error(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("批量下载用户为：")).append(Buildins.function().toString(userIDWrapper.param)).append(Buildins.function().toString("，请求返回报错为：")).append(Buildins.function().toString(((InterfaceError) rsp).errorMsg)).toString()));
            } else {
            } 

        } 
        return ;
    } 

}
