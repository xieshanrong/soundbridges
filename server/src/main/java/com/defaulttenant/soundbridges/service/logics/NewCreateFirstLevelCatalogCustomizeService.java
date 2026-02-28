package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CatalogRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.ApiReturnOfCreateFolderStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.CreateFolderBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.repository.NewCreateFirstLevelCatalogCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.CatalogRecordsEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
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
public class NewCreateFirstLevelCatalogCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private NewCreateFirstLevelCatalogCustomizeServiceMapper newCreateFirstLevelCatalogCustomizeServiceMapper;

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private CatalogRecordsEntityService catalogRecordsEntityService;

    @Autowired
    private NewCreateSecondLevelCatalogCustomizeService newCreateSecondLevelCatalogCustomizeService;

    public void newCreateFirstLevelCatalog(String userId, String token) {
        List<CatalogRecordsEntity> list = new ArrayList<>();
        String parentId = "";
        String catalogName = "";
        CreateFolderBodyStructure body = new CreateFolderBodyStructure();
        String appid = "";
        String secretKey = "";
        String channelId = "";
        ApiReturnOfCreateFolderStructure rsp = new ApiReturnOfCreateFolderStructure();
        CatalogRecordsEntity head = new CatalogRecordsEntity();
        CatalogRecordsEntity record = new CatalogRecordsEntity();
        parentId = "/myfaverapp"; 
        appid = naslConfigurationComponent.getCustomConfig("cloudDiskAppid"); 
        secretKey = naslConfigurationComponent.getCustomConfig("cloudDiskAppSecret"); 
        channelId = naslConfigurationComponent.getCustomConfig("cloudDiskChannelId"); 
        catalogName = naslConfigurationComponent.getCustomConfig("cloudDiskDirectoryName"); 
        list = Buildins.function().listTransform(newCreateFirstLevelCatalogCustomizeServiceMapper.getAnonymousStructure_ADFBD7CA6DD37AFBBA96AC1A5DCC0D42(userId), (item) -> item.catalogRecords); 
        body.parentFileId = parentId; 
        body.name = catalogName; 
        body.fileRenameMode = "refuse"; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("创建一级目录，用户ID为：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，入参为：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
        rsp = ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfCreateFolderStructure>().setUrl(appAddr.getAddr().getOrDefault("cloudDriveCapability", "") + "/richlifeApp/personalSaas/file/createFolder").setOpenSsl(appAddr.getAddr().get("cloudDriveCapability-OpenSSL")).addHeader("appId", appid).addHeader("secretKey", secretKey).addHeader("accessToken", token).addHeader("deviceid", userId).addHeader("channelId", channelId).setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfCreateFolderStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("创建一级目录，用户ID为：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(rsp))).toString()));
        if ((Buildins.function().equals(rsp.code, "0000"))) {
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(list); 
            } else {
            } 

            head.name = rsp.data.fileName; 
            head.parentId = 0L; 
            head.level = 1L; 
            head.userId = userId; 
            head.cloudDiskParentId = rsp.data.parentFileId; 
            head.catalogId = rsp.data.fileId; 
            head.fullPath = head.name; 

            record = catalogRecordsEntityService.createOrUpdate(head, null); 
            newCreateSecondLevelCatalogCustomizeService.newCreateSecondLevelCatalog(userId, token, record.catalogId, record.id);
        } else {
        } 

        return ;
    } 

}
