package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.repository.UpdateMaterialCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.ReadingMaterialCategoryEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UpdateMaterialCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private UpdateMaterialCustomizeServiceMapper updateMaterialCustomizeServiceMapper;

    @Autowired
    private ReadingMaterialCategoryEntityService readingMaterialCategoryEntityService;

    public void updateMaterial(Boolean materialBoolean, String materialUrl) {
        List<ReadingMaterialCategoryEntity> listMaterial = new ArrayList<>();
        List<ReadingMaterialCategoryEntity> newListMaterIal = new ArrayList<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("修改updateMaterial入参materialBoolean：")).append(Buildins.function().toString(materialBoolean)).append(Buildins.function().toString("，materialUrl：")).append(Buildins.function().toString(materialUrl)).toString()));
        listMaterial = Buildins.function().listTransform(updateMaterialCustomizeServiceMapper.getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(), (item) -> item.readingMaterialCategory); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("查询自定义分类数据：")).append(Buildins.function().toString(Buildins.function().length(listMaterial))).toString()));
        if (materialBoolean) {
            if ((Buildins.function().length(listMaterial).compareTo(0L) > 0)) {
                for (Long index = 0L; index < listMaterial.size(); index++) {
                    ReadingMaterialCategoryEntity item = listMaterial.get(index.intValue());
                    item.cover2 = materialUrl; 
                    Buildins.function().add(newListMaterIal, Buildins.function().clone(item));
                } 

                readingMaterialCategoryEntityService.batchUpdate(newListMaterIal, Arrays.asList("id", "cover2"));
            } else {
            } 

        } else {
            if ((Buildins.function().length(listMaterial).compareTo(0L) > 0)) {
                for (Long index = 0L; index < listMaterial.size(); index++) {
                    ReadingMaterialCategoryEntity item = listMaterial.get(index.intValue());
                    item.cover3 = materialUrl; 
                    Buildins.function().add(newListMaterIal, Buildins.function().clone(item));
                } 

                readingMaterialCategoryEntityService.batchUpdate(newListMaterIal, Arrays.asList("id", "cover3"));
            } else {
            } 

        } 

        return ;
    } 

}
