package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.QuickCateEntity; 
import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.ApiReturnOfTextCheckStructure; 
import com.defaulttenant.soundbridges.service.entities.QuickCateEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.Arrays; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UpdateQuickCateName1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private TextCheckCustomizeService textCheckCustomizeService;

    @Autowired
    private QuickCateEntityService quickCateEntityService;

    public Long updateQuickCateName1(String name, Long id) {
        LambdaParamWrapper<String> nameWrapper = new LambdaParamWrapper<>(name);
        LambdaParamWrapper<Long> idWrapper = new LambdaParamWrapper<>(id);
        QuickCateEntity res = new QuickCateEntity();
        ApiReturnOfTextCheckStructure res1 = new ApiReturnOfTextCheckStructure();
        Long result = 0L;
        res1 = textCheckCustomizeService.textCheck(nameWrapper.param); 
        if ((Buildins.function().notEquals(res1.rspdata.conclusionType, 1L))) {
            if ((Buildins.function().equals(res1.rspdata.conclusionType, 4L))) {
                result = 511L; 
            } else {
                result = 411L; 
            } 

            return result;
        } else {
        } 

        res = quickCateEntityService.update(Buildins.function().newWithInitiation(new QuickCateEntity(), _bean1 -> {
    _bean1.cateName = nameWrapper.param; 
    _bean1.id = idWrapper.param; 
} ), Arrays.asList("id", "cateName")); 
        if (Buildins.function().hasValue(res)) {
            result = 1L; 
        } else {
            result = 0L; 
        } 

        return result;
    } 

}
