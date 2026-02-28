package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.LCAPDataMetaStructureStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0695500381F1AB551742491037C6E904; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45; 
import com.defaulttenant.soundbridges.repository.LCAPLoadDataMetaManagementCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPLoadDataMetaManagementCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoadDataMetaManagementCustomizeServiceMapper lCAPLoadDataMetaManagementCustomizeServiceMapper;

    public List<LCAPDataMetaStructureStructure> lCAPLoadDataMetaManagement(String dataType, String search, Boolean isLogicAll) {
        List<AnonymousStructure_0695500381F1AB551742491037C6E904> searchEntitys = new ArrayList<>();
        List<AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45> searchLogics = new ArrayList<>();
        LCAPDataMetaStructureStructure dataResult = new LCAPDataMetaStructureStructure();
        List<String> nameList = new ArrayList<>();
        List<LCAPDataMetaStructureStructure> result = new ArrayList<>();
        if ((Buildins.function().equals(dataType, "entity"))) {
            searchEntitys = lCAPLoadDataMetaManagementCustomizeServiceMapper.getAnonymousStructure_0695500381F1AB551742491037C6E904(search); 
            for (Long index = 0L; index < searchEntitys.size(); index++) {
                AnonymousStructure_0695500381F1AB551742491037C6E904 item = searchEntitys.get(index.intValue());
                Buildins.function().clear(nameList, "shallow");
                nameList = Buildins.function().split(item.lCAPEntityMeta.entityName, ".", false); 
                if ((Buildins.function().length(nameList).compareTo(2L) >= 0)) {
                    dataResult.defaultDataSource = Buildins.function().get(nameList, 0L); 
                    dataResult.showDataName = Buildins.function().get(nameList, 1L); 
                } else {
                    dataResult.defaultDataSource = item.lCAPEntityMeta.entityName; 
                    dataResult.showDataName = item.lCAPEntityMeta.entityName; 
                } 

                dataResult.dataDescription = item.lCAPEntityMeta.entityDescription; 
                dataResult.dataName = item.lCAPEntityMeta.entityName; 
                dataResult.entityProperties = item.lCAPEntityMeta.properties; 
                dataResult.id = item.lCAPEntityMeta.id; 
                dataResult.logicProperties = Buildins.function().New(List.class); 
                dataResult.dataType = "entity"; 

                Buildins.function().add(result, Buildins.function().clone(dataResult));
            } 

        } else {
            if (isLogicAll) {
                searchLogics = lCAPLoadDataMetaManagementCustomizeServiceMapper.getAnonymousStructure_AE56CB94A33179D0A9EED126A5544B45(search); 
            } else {
                searchLogics = lCAPLoadDataMetaManagementCustomizeServiceMapper.getAnonymousStructure_AE56CB94A33179D0A9EED126A5544B451(search); 
            } 

            for (Long index = 0L; index < searchLogics.size(); index++) {
                AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45 item = searchLogics.get(index.intValue());
                Buildins.function().clear(nameList, "shallow");
                nameList = Buildins.function().split(item.lCAPLogicMeta.logicName, ".", false); 
                if ((Buildins.function().length(nameList).compareTo(2L) >= 0)) {
                    dataResult.defaultDataSource = Buildins.function().get(nameList, 0L); 
                    dataResult.showDataName = Buildins.function().get(nameList, 1L); 
                } else {
                    dataResult.defaultDataSource = item.lCAPLogicMeta.logicName; 
                    dataResult.showDataName = item.lCAPLogicMeta.logicName; 
                } 

                dataResult.dataDescription = item.lCAPLogicMeta.logicDescription; 
                dataResult.dataName = item.lCAPLogicMeta.logicName; 
                dataResult.entityProperties = Buildins.function().New(List.class); 
                dataResult.id = item.lCAPLogicMeta.id; 
                dataResult.logicProperties = item.lCAPLogicMeta.properties; 
                dataResult.dataType = "logic"; 

                Buildins.function().add(result, Buildins.function().clone(dataResult));
            } 

        } 

        return result;
    } 

}
