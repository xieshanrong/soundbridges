package com.defaulttenant.soundbridges.service.logics; 

import com.cola.cloudDisk.api.CloudDiskApi; 
import com.cola.cloudDisk.model.CreateCatalogExt; 
import com.cola.cloudDisk.model.CreateCatalogExtReq; 
import com.cola.cloudDisk.model.CreateCatalogVO; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CatalogRecordsEntity; 
import com.defaulttenant.soundbridges.repository.CreateCatalogCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.CatalogRecordsEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import java.util.ArrayList; 
import java.util.List; 
import java.util.Objects; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateCatalogCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CreateCatalogCustomizeServiceMapper createCatalogCustomizeServiceMapper;

    @Autowired
    private CloudDiskApi cloudDiskApi;

    @Autowired
    private CatalogRecordsEntityService catalogRecordsEntityService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    public void createCatalog(String moduleName, String timeStr, String userId, String token) {
        LambdaParamWrapper<String> moduleNameWrapper = new LambdaParamWrapper<>(moduleName);
        LambdaParamWrapper<String> userIdWrapper = new LambdaParamWrapper<>(userId);
        List<CatalogRecordsEntity> list = new ArrayList<>();
        LambdaParamWrapper<CatalogRecordsEntity> head = new LambdaParamWrapper<>(new CatalogRecordsEntity());
        String parentId = "";
        Long level = 0L;
        LambdaParamWrapper<String> name = new LambdaParamWrapper<>("");
        LambdaParamWrapper<Long> newLevel = new LambdaParamWrapper<>(0L);
        CreateCatalogExt body = new CreateCatalogExt();
        LambdaParamWrapper<CreateCatalogVO> rsp = new LambdaParamWrapper<>(new CreateCatalogVO());
        CreateCatalogExtReq catalog = new CreateCatalogExtReq();
        list = Buildins.function().listTransform(createCatalogCustomizeServiceMapper.getAnonymousStructure_ADFBD7CA6DD37AFBBA96AC1A5DCC0D42(moduleNameWrapper.param, userIdWrapper.param), (item) -> item.catalogRecords); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            Buildins.function().clear(head.param, "deep");
            head.param = Buildins.function().listHead(list); 
            level = head.param.level; 
{
                Long _it0 = level;
                if (Buildins.function().equals((Objects.isNull(_it0) ? null : new BigDecimal(String.valueOf(_it0))), (Objects.isNull(1L) ? null : new BigDecimal(String.valueOf(1L))))) {
                    name.param = timeStr; 
                    newLevel.param = 2L; 
                    catalog.parentCatalogID = head.param.cloudDiskParentId; 
                    catalog.newCatalogName = timeStr; 

                    body.accessToken = token; 
                    body.deviceId = userIdWrapper.param; 
                    body.createCatalogExtReq = catalog; 

                    rsp.param = cloudDiskApi.createCloudCatalogApi(body); 
                    catalogRecordsEntityService.create(Buildins.function().newWithInitiation(new CatalogRecordsEntity(), _bean1 -> {
    _bean1.name = name.param; 
    _bean1.parentId = head.param.id; 
    _bean1.fullPath = new StringBuilder().append(Buildins.function().toString(head.param.name)).append(Buildins.function().toString("/")).append(Buildins.function().toString(name.param)).toString(); 
    _bean1.level = newLevel.param; 
    _bean1.moduleName = moduleNameWrapper.param; 
    _bean1.userId = userIdWrapper.param; 
    _bean1.cloudDiskParentId = head.param.catalogId; 
    _bean1.catalogId = rsp.param.catalogID; 
} ));
                } else {
                } 

            } 
        } else {
            parentId = naslConfigurationComponent.getCustomConfig("cloudDiskParentCatalogId"); 
            catalog.newCatalogName = moduleNameWrapper.param; 
            catalog.parentCatalogID = parentId; 

            body.accessToken = token; 
            body.deviceId = userIdWrapper.param; 
            body.createCatalogExtReq = catalog; 

            rsp.param = cloudDiskApi.createCloudCatalogApi(body); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("创建文件夹返回：")).append(Buildins.function().toString(JacksonUtils.toJson(rsp.param))).toString()));
            if (Buildins.function().hasValue(rsp.param.catalogID)) {
                head.param.name = moduleNameWrapper.param; 
                head.param.parentId = 0L; 
                head.param.fullPath = moduleNameWrapper.param; 
                head.param.level = 1L; 
                head.param.moduleName = moduleNameWrapper.param; 
                head.param.userId = userIdWrapper.param; 
                head.param.cloudDiskParentId = parentId; 
                head.param.catalogId = rsp.param.catalogID; 

                catalogRecordsEntityService.create(head.param);
                this.createCatalog(moduleNameWrapper.param, timeStr, userIdWrapper.param, token);
            } else {
            } 

        } 

        return ;
    } 

}
