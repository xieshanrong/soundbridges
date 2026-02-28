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
import com.defaulttenant.soundbridges.repository.NewCreateCatalogCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.CatalogRecordsEntityService; 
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
public class NewCreateCatalogCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NewCreateCatalogCustomizeServiceMapper newCreateCatalogCustomizeServiceMapper;

    @Autowired
    private QueryFirstLevelCustomizeService queryFirstLevelCustomizeService;

    @Autowired
    private CloudDiskApi cloudDiskApi;

    @Autowired
    private CatalogRecordsEntityService catalogRecordsEntityService;

    public CatalogRecordsEntity newCreateCatalog(String moduleName, String timeStr, String userId, String token) {
        LambdaParamWrapper<String> moduleNameWrapper = new LambdaParamWrapper<>(moduleName);
        List<CatalogRecordsEntity> list = new ArrayList<>();
        CatalogRecordsEntity head = new CatalogRecordsEntity();
        String parentId = "";
        CreateCatalogExt body = new CreateCatalogExt();
        CreateCatalogVO rsp = new CreateCatalogVO();
        CreateCatalogExtReq catalog = new CreateCatalogExtReq();
        CatalogRecordsEntity firstLevel = new CatalogRecordsEntity();
        SelectCatalogVO diskRsp = new SelectCatalogVO();
        GetDisk diskBody = new GetDisk();
        List<CatalogInfo> filterDto = new ArrayList<>();
        CatalogInfo filterHead = new CatalogInfo();
        String secCatalogId = "";
        CatalogRecordsEntity result = new CatalogRecordsEntity();
        list = Buildins.function().listTransform(newCreateCatalogCustomizeServiceMapper.getAnonymousStructure_ADFBD7CA6DD37AFBBA96AC1A5DCC0D42(moduleNameWrapper.param, userId), (item) -> item.catalogRecords); 
        firstLevel = queryFirstLevelCustomizeService.queryFirstLevel(userId); 
        diskBody.catalogID = firstLevel.catalogId; 
        diskBody.accessToken = token; 
        diskBody.deviceId = userId; 
        diskBody.startNumber = LogicCallUtils.toDependenceType((-1L)); 


        diskRsp = cloudDiskApi.selectCloudCatalogApi(diskBody); 
        if ((Buildins.function().length(diskRsp.catalogInfoList).compareTo(0L) > 0)) {
            filterDto = Buildins.function().listFilter(diskRsp.catalogInfoList, (item) -> (Buildins.function().equals(item.catalogName, moduleNameWrapper.param))); 
            if ((Buildins.function().length(filterDto).compareTo(0L) > 0)) {
                filterHead = Buildins.function().listHead(filterDto); 
                secCatalogId = filterHead.catalogID; 
            } else {
            } 

        } else {
        } 

        if (Buildins.function().hasValue(secCatalogId)) {
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(list); 
                head.catalogId = secCatalogId; 
                head.name = filterHead.catalogName; 

            } else {
                parentId = firstLevel.catalogId; 
                head.level = 2L; 
                head.userId = userId; 
                head.cloudDiskParentId = parentId; 
                head.fullPath = new StringBuilder().append(Buildins.function().toString(firstLevel.name)).append(Buildins.function().toString("/")).append(Buildins.function().toString(filterHead.catalogName)).toString(); 
                head.parentId = firstLevel.id; 
                head.name = filterHead.catalogName; 
                head.moduleName = filterHead.catalogName; 
                head.catalogId = secCatalogId; 

            } 

            result = catalogRecordsEntityService.createOrUpdate(head, null); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("看下二级目录更新：")).append(Buildins.function().toString(result)).toString()));
        } else {
            parentId = firstLevel.catalogId; 
            catalog.newCatalogName = moduleNameWrapper.param; 
            catalog.parentCatalogID = parentId; 

            body.accessToken = token; 
            body.deviceId = userId; 
            body.createCatalogExtReq = catalog; 

            rsp = cloudDiskApi.createCloudCatalogApi(body); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("创建文件夹返回：")).append(Buildins.function().toString(JacksonUtils.toJson(rsp))).toString()));
            if (Buildins.function().hasValue(rsp.catalogID)) {
                head.name = moduleNameWrapper.param; 
                head.level = 2L; 
                head.moduleName = moduleNameWrapper.param; 
                head.userId = userId; 
                head.cloudDiskParentId = parentId; 
                head.catalogId = rsp.catalogID; 
                head.fullPath = new StringBuilder().append(Buildins.function().toString(firstLevel.name)).append(Buildins.function().toString("/")).append(Buildins.function().toString(moduleNameWrapper.param)).toString(); 
                head.parentId = firstLevel.id; 

                result = catalogRecordsEntityService.create(head); 
            } else {
            } 

        } 

        return result;
    } 

}
