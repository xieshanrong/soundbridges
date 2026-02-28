package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.ApiReturnOfTextCheckStructure; 
import com.defaulttenant.soundbridges.repository.CreateMaterialDetailCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.MaterialDetailEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateMaterialDetailCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private TextCheckCustomizeService textCheckCustomizeService;

    @Autowired
    private CreateMaterialDetailCustomizeServiceMapper createMaterialDetailCustomizeServiceMapper;

    @Autowired
    private MaterialDetailEntityService materialDetailEntityService;

    public Long createMaterialDetail(String name, Long id) {
        LambdaParamWrapper<String> nameWrapper = new LambdaParamWrapper<>(name);
        LambdaParamWrapper<Long> idWrapper = new LambdaParamWrapper<>(id);
        MaterialDetailEntity variable1 = new MaterialDetailEntity();
        Long lisL = 0L;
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

        lisL = Buildins.function().length(createMaterialDetailCustomizeServiceMapper.getAnonymousStructure_C39ED7CEC5487479E2775D92C703BD66(idWrapper.param)); 
        if ((lisL.compareTo(200L) < 0)) {
            variable1 = materialDetailEntityService.create(Buildins.function().newWithInitiation(new MaterialDetailEntity(), _bean1 -> {
    _bean1.category_id = idWrapper.param; 
    _bean1.content = nameWrapper.param; 
} )); 
            if (Buildins.function().hasValue(variable1.id)) {
                result = 1L; 
            } else {
                result = 0L; 
            } 

        } else {
            result = 0L; 
        } 

        return result;
    } 

}
