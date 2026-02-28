package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.ApiReturnOfTextCheckStructure; 
import com.defaulttenant.soundbridges.service.entities.ReadingMaterialCategoryEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.Arrays; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UpdateCateNameCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private TextCheckCustomizeService textCheckCustomizeService;

    @Autowired
    private ReadingMaterialCategoryEntityService readingMaterialCategoryEntityService;

    public String updateCateName(String name, Long id) {
        LambdaParamWrapper<String> nameWrapper = new LambdaParamWrapper<>(name);
        LambdaParamWrapper<Long> idWrapper = new LambdaParamWrapper<>(id);
        ReadingMaterialCategoryEntity res = new ReadingMaterialCategoryEntity();
        ApiReturnOfTextCheckStructure res1 = new ApiReturnOfTextCheckStructure();
        String result = "";
        res1 = textCheckCustomizeService.textCheck(nameWrapper.param); 
        if ((Buildins.function().notEquals(res1.rspdata.conclusionType, 1L))) {
            if ((Buildins.function().equals(res1.rspdata.conclusionType, 4L))) {
                result = "iuytw8947sdvx-511"; 
            } else {
                result = "iuytw8947sdvx-411"; 
            } 

            return result;
        } else {
        } 

        res = readingMaterialCategoryEntityService.update(Buildins.function().newWithInitiation(new ReadingMaterialCategoryEntity(), _bean1 -> {
    _bean1.id = idWrapper.param; 
    _bean1.materialName = nameWrapper.param; 
} ), Arrays.asList("id", "materialName")); 
        result = Buildins.function().clone(res.materialName); 
        return result;
    } 

}
