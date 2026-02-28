package com.defaulttenant.soundbridges.service.logics; 

import com.cola.cloudDisk.api.CloudDiskApi; 
import com.cola.cloudDisk.model.CatalogInfo; 
import com.cola.cloudDisk.model.CreateCatalogExt; 
import com.cola.cloudDisk.model.CreateCatalogExtReq; 
import com.cola.cloudDisk.model.CreateCatalogVO; 
import com.cola.cloudDisk.model.GetDisk; 
import com.cola.cloudDisk.model.SelectCatalogVO; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CatalogRecordsEntity; 
import com.defaulttenant.soundbridges.repository.CreateFirstLevelCatalogCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.CatalogRecordsEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateFirstLevelCatalogCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private CreateFirstLevelCatalogCustomizeServiceMapper createFirstLevelCatalogCustomizeServiceMapper;

    @Autowired
    private CloudDiskApi cloudDiskApi;

    @Autowired
    private CatalogRecordsEntityService catalogRecordsEntityService;

    public CatalogRecordsEntity createFirstLevelCatalog(String userId, String token) {
        List<CatalogRecordsEntity> list = new ArrayList<>();
        CatalogRecordsEntity head = new CatalogRecordsEntity();
        String parentId = "";
        CreateCatalogExt body = new CreateCatalogExt();
        CreateCatalogVO rsp = new CreateCatalogVO();
        CreateCatalogExtReq catalog = new CreateCatalogExtReq();
        GetDisk diskBody = new GetDisk();
        SelectCatalogVO diskRsp = new SelectCatalogVO();
        LambdaParamWrapper<String> catalogName = new LambdaParamWrapper<>("");
        List<CatalogInfo> filterDto = new ArrayList<>();
        CatalogInfo filterHead = new CatalogInfo();
        String firstCatalogID = "";
        CatalogRecordsEntity result = new CatalogRecordsEntity();
        parentId = naslConfigurationComponent.getCustomConfig("cloudDiskParentCatalogId"); 
        catalogName.param = naslConfigurationComponent.getCustomConfig("cloudDiskDirectoryName"); 
        list = Buildins.function().listTransform(createFirstLevelCatalogCustomizeServiceMapper.getAnonymousStructure_ADFBD7CA6DD37AFBBA96AC1A5DCC0D42(userId), (item) -> item.catalogRecords); 
        diskBody.catalogID = parentId; 
        diskBody.accessToken = token; 
        diskBody.deviceId = userId; 
        diskBody.startNumber = LogicCallUtils.toDependenceType((-1L)); 


        diskRsp = cloudDiskApi.selectCloudCatalogApi(diskBody); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("云盘目录查询返回：")).append(Buildins.function().toString(JacksonUtils.toJson(diskRsp))).toString()));
        if ((Buildins.function().length(diskRsp.catalogInfoList).compareTo(0L) > 0)) {
            filterDto = Buildins.function().listFilter(diskRsp.catalogInfoList, (item) -> (Buildins.function().equals(item.catalogName, catalogName.param))); 
            if ((Buildins.function().length(filterDto).compareTo(0L) > 0)) {
                filterHead = Buildins.function().listHead(filterDto); 
                firstCatalogID = filterHead.catalogID; 
            } else {
            } 

        } else {
        } 

        if (Buildins.function().hasValue(firstCatalogID)) {
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(list); 
                head.catalogId = firstCatalogID; 

            } else {
                head.parentId = 0L; 
                head.level = 1L; 
                head.userId = userId; 
                head.cloudDiskParentId = parentId; 
                head.catalogId = firstCatalogID; 
                head.name = filterHead.catalogName; 
                head.fullPath = filterHead.catalogName; 

            } 

            result = catalogRecordsEntityService.createOrUpdate(head, null); 
        } else {
            catalog.parentCatalogID = parentId; 
            catalog.newCatalogName = catalogName.param; 

            body.accessToken = token; 
            body.deviceId = userId; 
            body.createCatalogExtReq = catalog; 

            rsp = cloudDiskApi.createCloudCatalogApi(body); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("创建一级目录返回：")).append(Buildins.function().toString(JacksonUtils.toJson(rsp))).toString()));
            if (Buildins.function().hasValue(rsp.catalogID)) {
                head.parentId = 0L; 
                head.level = 1L; 
                head.userId = userId; 
                head.cloudDiskParentId = parentId; 
                head.catalogId = rsp.catalogID; 
                head.name = catalogName.param; 
                head.fullPath = catalogName.param; 

                result = catalogRecordsEntityService.create(head); 
            } else {
            } 

        } 

        return result;
    } 

}
