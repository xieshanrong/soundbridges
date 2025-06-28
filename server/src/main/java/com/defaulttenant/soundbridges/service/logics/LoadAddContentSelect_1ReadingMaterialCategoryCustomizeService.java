package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.repository.LoadAddContentSelect_1ReadingMaterialCategoryCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LoadAddContentSelect_1ReadingMaterialCategoryCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadAddContentSelect_1ReadingMaterialCategoryCustomizeServiceMapper loadAddContentSelect_1ReadingMaterialCategoryCustomizeServiceMapper;

    public AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8 loadAddContentSelect_1ReadingMaterialCategory(Long page, Long size) {
        AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8 result = new AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8();
        result = CommonFunctionUtil.createListPage(loadAddContentSelect_1ReadingMaterialCategoryCustomizeServiceMapper.getAnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD(page, size), loadAddContentSelect_1ReadingMaterialCategoryCustomizeServiceMapper.countAnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD(page, size).intValue(), AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8.class); 
        return result;
    } 

}
