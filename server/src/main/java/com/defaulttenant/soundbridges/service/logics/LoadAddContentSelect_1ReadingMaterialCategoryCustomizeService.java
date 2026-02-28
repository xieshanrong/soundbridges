package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5697BCF75309A084884DC43EC220ACB9; 
import com.defaulttenant.soundbridges.repository.LoadAddContentSelect_1ReadingMaterialCategoryCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadAddContentSelect_1ReadingMaterialCategoryCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadAddContentSelect_1ReadingMaterialCategoryCustomizeServiceMapper loadAddContentSelect_1ReadingMaterialCategoryCustomizeServiceMapper;

    public AnonymousStructure_5697BCF75309A084884DC43EC220ACB9 loadAddContentSelect_1ReadingMaterialCategory(Long page, Long size, String filterText) {
        AnonymousStructure_5697BCF75309A084884DC43EC220ACB9 result = new AnonymousStructure_5697BCF75309A084884DC43EC220ACB9();
        result = Buildins.function().createListPage(loadAddContentSelect_1ReadingMaterialCategoryCustomizeServiceMapper.getAnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5(page, size, filterText), loadAddContentSelect_1ReadingMaterialCategoryCustomizeServiceMapper.countAnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5(page, size, filterText).intValue(), AnonymousStructure_5697BCF75309A084884DC43EC220ACB9.class); 
        return result;
    } 

}
