package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9136E7C489C4053C7CC04C0172102CA; 
import com.defaulttenant.soundbridges.repository.GetMaterialCategoryCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetMaterialCategoryCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetMaterialCategoryCustomizeServiceMapper getMaterialCategoryCustomizeServiceMapper;

    public List<AnonymousStructure_F9136E7C489C4053C7CC04C0172102CA> getMaterialCategory(MaterTypeEnum type) {
        List<AnonymousStructure_F9136E7C489C4053C7CC04C0172102CA> result = new ArrayList<>();
        result = Buildins.function().listTransform(getMaterialCategoryCustomizeServiceMapper.getAnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5(type), (item) -> item.readingMaterialCategory); 
        return result;
    } 

}
