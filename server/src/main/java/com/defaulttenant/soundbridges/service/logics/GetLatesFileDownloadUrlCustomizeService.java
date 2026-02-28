package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.BlessingRecordsEntity; 
import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.ShareBlessingRecordStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.ApiReturnOfBatchGetDownloadUrlStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.BatchGetDownloadUrlBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.FileBatchGetDownloadUrlItemsStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.repository.GetLatesFileDownloadUrlCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.BlessingRecordsEntityService; 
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
public class GetLatesFileDownloadUrlCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private BlessingRecordsEntityService blessingRecordsEntityService;

    @Autowired
    private GetExpireYunPanByUserIdCustomizeService getExpireYunPanByUserIdCustomizeService;

    @Autowired
    private GetLatesFileDownloadUrlCustomizeServiceMapper getLatesFileDownloadUrlCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Resource
    private AppAddrProperties appAddr;

    public ShareBlessingRecordStructure getLatesFileDownloadUrl(Long blessingRecordId) {
        LambdaParamWrapper<BatchGetDownloadUrlBodyStructure> body = new LambdaParamWrapper<>(new BatchGetDownloadUrlBodyStructure());
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> secretKey = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> channelId = new LambdaParamWrapper<>("");
        Object rsp = new Object();
        List<String> listFileId = new ArrayList<>();
        List<FileBatchGetDownloadUrlItemsStructure> rsplist = new ArrayList<>();
        LambdaParamWrapper<String> userID = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> token = new LambdaParamWrapper<>("");
        BlessingRecordsEntity blessingRecords = new BlessingRecordsEntity();
        String contentId = "";
        String expire = "";
        List<CloudDiskRecordEntity> dataList = new ArrayList<>();
        List<AnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF> resultData = new ArrayList<>();
        ShareBlessingRecordStructure result = new ShareBlessingRecordStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getLa入参tesFileDownloadUrl入参：")).append(Buildins.function().toString(blessingRecordId)).toString()));
        blessingRecords = blessingRecordsEntityService.get(blessingRecordId); 
        if (Buildins.function().hasValue(blessingRecords.audioId)) {
            expire = getExpireYunPanByUserIdCustomizeService.getExpireYunPanByUserId(blessingRecords.userId); 
            if ((Buildins.function().equals(expire, "1"))) {
                contentId = blessingRecords.audioId; 
                userID.param = blessingRecords.userId; 
                dataList = Buildins.function().listTransform(getLatesFileDownloadUrlCustomizeServiceMapper.getAnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A(userID.param), (item) -> item.cloudDiskRecord); 
                if ((Buildins.function().length(dataList).compareTo(0L) > 0)) {
                    token.param = Buildins.function().listHead(dataList).token; 
                    Buildins.function().add(listFileId, contentId);
                    appid.param = naslConfigurationComponent.getCustomConfig("cloudDiskAppid"); 
                    secretKey.param = naslConfigurationComponent.getCustomConfig("cloudDiskAppSecret"); 
                    channelId.param = naslConfigurationComponent.getCustomConfig("cloudDiskChannelId"); 
                    body.param.fileIds = listFileId; 
                    body.param.expireSec = 86400L; 

                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("批量下载用户为：")).append(Buildins.function().toString(userID.param)).append(Buildins.function().toString("，请求参数为：")).append(Buildins.function().toString(JacksonUtils.toJson(body.param))).toString()));
                    rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfBatchGetDownloadUrlStructure>().setUrl(appAddr.getAddr().getOrDefault("cloudDriveCapability", "") + "/richlifeApp/personalSaas/file/batchGetDownloadUrl").setOpenSsl(appAddr.getAddr().get("cloudDriveCapability-OpenSSL")).addHeader("appId", appid.param).addHeader("secretKey", secretKey.param).addHeader("accessToken", token.param).addHeader("deviceid", userID.param).addHeader("channelId", channelId.param).setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfBatchGetDownloadUrlStructure.class)).getResult(), true, null); 
{
                        Object _it0 = rsp;
                        if (_it0 instanceof ApiReturnOfBatchGetDownloadUrlStructure) {
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("批量下载用户为：")).append(Buildins.function().toString(userID.param)).append(Buildins.function().toString("，请求返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(((ApiReturnOfBatchGetDownloadUrlStructure) rsp)))).toString()));
                            if ((Buildins.function().equals(((ApiReturnOfBatchGetDownloadUrlStructure) rsp).code, "0000"))) {
                                rsplist = ((ApiReturnOfBatchGetDownloadUrlStructure) rsp).data.items; 
                                for (Long index = 0L; index < rsplist.size(); index++) {
                                    FileBatchGetDownloadUrlItemsStructure item = rsplist.get(index.intValue());
                                    if ((Buildins.function().equals(contentId, item.fileId))) {
                                        blessingRecords.audioBlessingUrl = item.url; 
                                        break; 
                                    } else {
                                    } 

                                } 

                                blessingRecordsEntityService.update(blessingRecords, Arrays.asList("id", "audioBlessingUrl"));
                                resultData = Buildins.function().listTransform(getLatesFileDownloadUrlCustomizeServiceMapper.getAnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF(blessingRecordId), (item) -> item); 
                                if ((Buildins.function().length(resultData).compareTo(0L) > 0)) {
                                    result.code = "0"; 
                                    result.msg = "成功"; 
                                    result.dataBt = Buildins.function().listHead(resultData).blessingTemplate; 
                                    result.dataBr = Buildins.function().listHead(resultData).blessingRecords; 

                                } else {
                                } 

                            } else {
                            } 

                        } else if (_it0 instanceof InterfaceError) {
                            LCAP_LOGGER.error(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("批量下载用户为：")).append(Buildins.function().toString(userID.param)).append(Buildins.function().toString("，请求返回报错为：")).append(Buildins.function().toString(((InterfaceError) rsp).errorMsg)).toString()));
                            result.code = "1"; 
                            result.msg = "分享失败"; 

                        } else {
                        } 

                    } 
                } else {
                    result.code = "1"; 
                    result.msg = "云盘数据不存在，分享失败"; 

                } 

            } else {
                result.code = "1"; 
                result.msg = "云盘失效，分享失败"; 

            } 

        } else {
            result.code = "1"; 
            result.msg = "数据失效，分享失败"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getLatesFileDownloadUrl回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
