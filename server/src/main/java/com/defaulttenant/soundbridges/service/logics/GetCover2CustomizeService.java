package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.service.entities.ReadingMaterialCategoryEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCover2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ReadingMaterialCategoryEntityService readingMaterialCategoryEntityService;

    public String getCover2(Long id) {
        ReadingMaterialCategoryEntity list = new ReadingMaterialCategoryEntity();
        String result = "";
        list = readingMaterialCategoryEntityService.get(id); 
        if (Buildins.function().hasValue(list)) {
            result = list.cover1; 
        } else {
        } 

        return result;
    } 

}
