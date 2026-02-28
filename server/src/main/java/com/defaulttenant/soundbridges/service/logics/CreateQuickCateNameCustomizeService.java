package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.QuickCateEntity; 
import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.ApiReturnOfTextCheckStructure; 
import com.defaulttenant.soundbridges.repository.CreateQuickCateNameCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.QuickCateEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateQuickCateNameCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private TextCheckCustomizeService textCheckCustomizeService;

    @Autowired
    private CreateQuickCateNameCustomizeServiceMapper createQuickCateNameCustomizeServiceMapper;

    @Autowired
    private QuickCateEntityService quickCateEntityService;

    public Long createQuickCateName(String name) {
        LambdaParamWrapper<String> nameWrapper = new LambdaParamWrapper<>(name);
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

        if ((Buildins.function().length(createQuickCateNameCustomizeServiceMapper.getAnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D(GlobalContext.getSessionVariable().currentUser)).compareTo(3L) >= 0)) {
            result = null; 
        } else {
            res = quickCateEntityService.create(Buildins.function().newWithInitiation(new QuickCateEntity(), _bean1 -> {
    _bean1.cateName = nameWrapper.param; 
    _bean1.createUId = GlobalContext.getSessionVariable().currentUser.userId; 
} )); 
            result = Buildins.function().clone(res.id); 
        } 

        return result;
    } 

}
