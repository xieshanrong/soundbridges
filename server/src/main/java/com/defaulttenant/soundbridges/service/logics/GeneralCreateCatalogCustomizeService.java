package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.ApiReturnOfCreateFolderStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.CreateFolderBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class GeneralCreateCatalogCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfCreateFolderStructure generalCreateCatalog(String parentId, String catalogName, String userId, String token) {
        CreateFolderBodyStructure body = new CreateFolderBodyStructure();
        String appid = "";
        String secretKey = "";
        String channelId = "";
        ApiReturnOfCreateFolderStructure result = new ApiReturnOfCreateFolderStructure();
        appid = naslConfigurationComponent.getCustomConfig("cloudDiskAppid"); 
        secretKey = naslConfigurationComponent.getCustomConfig("cloudDiskAppSecret"); 
        channelId = naslConfigurationComponent.getCustomConfig("cloudDiskChannelId"); 
        body.parentFileId = parentId; 
        body.name = catalogName; 
        body.fileRenameMode = "refuse"; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("创建目录，用户ID为：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，入参为：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
        result = ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfCreateFolderStructure>().setUrl(appAddr.getAddr().getOrDefault("cloudDriveCapability", "") + "/richlifeApp/personalSaas/file/createFolder").setOpenSsl(appAddr.getAddr().get("cloudDriveCapability-OpenSSL")).addHeader("appId", appid).addHeader("secretKey", secretKey).addHeader("accessToken", token).addHeader("deviceid", userId).addHeader("channelId", channelId).setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfCreateFolderStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("创建目录，用户ID为：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
