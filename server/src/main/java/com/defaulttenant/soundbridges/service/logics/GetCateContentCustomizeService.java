package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.repository.GetCateContentCustomizeServiceMapper; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetCateContentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCateContentCustomizeServiceMapper getCateContentCustomizeServiceMapper;

    public List<MaterialDetailEntity> getCateContent(Long id) {
        List<MaterialDetailEntity> result = new ArrayList<>();
        result = CommonFunctionUtil.listTransform(getCateContentCustomizeServiceMapper.getAnonymousStructure_068361C309EA0A0679D71B6F41A3CBE1(id), (item) -> item.materialDetail); 
        return result;
    } 

}
