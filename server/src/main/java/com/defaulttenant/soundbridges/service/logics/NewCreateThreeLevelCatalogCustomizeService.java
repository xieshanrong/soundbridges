package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CatalogRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.ApiReturnOfCreateFolderStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.CreateFolderBodyStructure; 
import com.defaulttenant.soundbridges.repository.NewCreateThreeLevelCatalogCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.CatalogRecordsEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class NewCreateThreeLevelCatalogCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NewCreateThreeLevelCatalogCustomizeServiceMapper newCreateThreeLevelCatalogCustomizeServiceMapper;

    @Autowired
    private GeneralCreateCatalogCustomizeService generalCreateCatalogCustomizeService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private CatalogRecordsEntityService catalogRecordsEntityService;

    public void newCreateThreeLevelCatalog() {
        List<CatalogRecordsEntity> list = new ArrayList<>();
        String parentId = "";
        String catalogName = "";
        CreateFolderBodyStructure body = new CreateFolderBodyStructure();
        String userId = "";
        String token = "";
        List<AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185> recordList = new ArrayList<>();
        AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185 tokenHead = new AnonymousStructure_0ADA38BE9B93A1BB21FD524399B11185();
        String daytime = "";
        CatalogRecordsEntity threeLevel = new CatalogRecordsEntity();
        ApiReturnOfCreateFolderStructure threeRsp = new ApiReturnOfCreateFolderStructure();
        String cloudDiskDirectoryName = "";
        CatalogRecordsEntity twolevel = new CatalogRecordsEntity();
        CatalogRecordsEntity updatePo = new CatalogRecordsEntity();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        recordList = Buildins.function().listTransform(newCreateThreeLevelCatalogCustomizeServiceMapper.getAnonymousStructure_8D570B91F379C315936BA649AD1B5688(userId), (item) -> item.cloudDiskRecord); 
        if ((Buildins.function().length(recordList).compareTo(0L) > 0)) {
            tokenHead = Buildins.function().listHead(recordList); 
            token = tokenHead.token; 
            daytime = new StringBuilder().append(Buildins.function().toString(Buildins.function().currDate("global"))).toString(); 
            catalogName = daytime; 
            list = Buildins.function().listTransform(newCreateThreeLevelCatalogCustomizeServiceMapper.getAnonymousStructure_ADFBD7CA6DD37AFBBA96AC1A5DCC0D42(userId), (item) -> item.catalogRecords); 
            threeLevel = Buildins.function().listFind(list, (item) -> (Buildins.function().equals(item.level, 3L))); 
            updatePo = Buildins.function().newWithInitiation(new CatalogRecordsEntity(), _bean1 -> {}); 
            if (Buildins.function().hasValue(threeLevel)) {
                threeRsp = generalCreateCatalogCustomizeService.generalCreateCatalog(threeLevel.cloudDiskParentId, threeLevel.name, userId, token); 
                updatePo.id = threeLevel.id; 
                updatePo.parentId = threeLevel.parentId; 
                updatePo.createdTime = threeLevel.createdTime; 
                updatePo.createdBy = threeLevel.createdBy; 

            } else {
                twolevel = Buildins.function().listFind(list, (item) -> (Buildins.function().equals(item.level, 2L))); 
                if (Buildins.function().hasValue(twolevel)) {
                    threeRsp = generalCreateCatalogCustomizeService.generalCreateCatalog(twolevel.catalogId, catalogName, userId, token); 
                    updatePo.parentId = twolevel.id; 

                } else {
                } 

            } 

            if ((Buildins.function().equals(threeRsp.code, "0000"))) {
                cloudDiskDirectoryName = naslConfigurationComponent.getCustomConfig("cloudDiskDirectoryName"); 
                updatePo.cloudDiskParentId = threeRsp.data.parentFileId; 
                updatePo.catalogId = threeRsp.data.fileId; 
                updatePo.name = threeRsp.data.fileName; 
                updatePo.fullPath = new StringBuilder().append(Buildins.function().toString(cloudDiskDirectoryName)).append(Buildins.function().toString("/视频朗读/")).append(Buildins.function().toString(threeRsp.data.fileName)).toString(); 
                updatePo.level = 3L; 
                updatePo.userId = userId; 

                catalogRecordsEntityService.createOrUpdate(updatePo, null);
            } else {
            } 

        } else {
        } 

        return ;
    } 

}
