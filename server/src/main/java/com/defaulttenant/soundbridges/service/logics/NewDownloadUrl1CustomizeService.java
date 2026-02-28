package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.DowloadParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.DowloadResultStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudEduMobileCloudDisk.DownloadRequestStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudEduMobileCloudDisk.VideoparamStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.DowloadStrService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class NewDownloadUrl1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private DowloadStrService dowloadStrService;

    public DowloadResultStructure newDownloadUrl1(String contentId, String phone, String userId, String accesstoken) {
        LambdaParamWrapper<String> contentIdWrapper = new LambdaParamWrapper<>(contentId);
        LambdaParamWrapper<String> phoneWrapper = new LambdaParamWrapper<>(phone);
        VideoparamStructure body = new VideoparamStructure();
        String cloudAppid = "";
        String cloudAppSecret = "";
        String channelId = "";
        String rsp = "";
        String resultStr = "";
        DowloadResultStructure result = new DowloadResultStructure();
        cloudAppid = naslConfigurationComponent.getCustomConfig("cloudDiskAppid"); 
        cloudAppSecret = naslConfigurationComponent.getCustomConfig("cloudDiskAppSecret"); 
        channelId = naslConfigurationComponent.getCustomConfig("cloudDiskChannelId"); 
        body.downloadRequest = Buildins.function().newWithInitiation(new DownloadRequestStructure(), _bean1 -> {
    _bean1.contentID = contentIdWrapper.param; 
    _bean1.OwnerMSISDN = phoneWrapper.param; 
} ); 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("下载入参：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
        rsp = ClientContext.get("HTTPS").call(new HttpCallRequest<Object, String>().setUrl(appAddr.getAddr().getOrDefault("cloudEduMobileCloudDisk", "") + "/richlifeApp/devapp/downloadRequest").setOpenSsl(appAddr.getAddr().get("cloudEduMobileCloudDisk-OpenSSL")).addHeader("Content-Type", "text/xml;UTF-8").addHeader("appid", cloudAppid).addHeader("secretkey", cloudAppSecret).addHeader("accesstoken", accesstoken).addHeader("deviceid", userId).addHeader("channelId", channelId).setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(String.class)).getResult(); 
        resultStr = dowloadStrService.dowloadStr(rsp, true); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("看下载resultStr：")).append(Buildins.function().toString(resultStr)).toString()));
        if (Buildins.function().hasValue(resultStr)) {
            result = JacksonUtils.fromJson(resultStr, DowloadResultStructure.class); 
        } else {
            result.result = Buildins.function().newWithInitiation(new DowloadParamStructure(), _bean1 -> {
    _bean1.desc = "转换数据失败"; 
    _bean1.resultCode = 1L; 
} ); 
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("下载返回：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
