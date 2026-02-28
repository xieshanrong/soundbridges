package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.GetCateDetailCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCateDetailCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCateDetailCustomizeServiceMapper getCateDetailCustomizeServiceMapper;

    public String getCateDetail(Long id) {
        String result = "";
        result = Buildins.function().listHead(getCateDetailCustomizeServiceMapper.getAnonymousStructure_221988E163DF6095C4BDE0FF5C2B875A(id)).readingMaterialCategory.materialName; 
        return result;
    } 

}
