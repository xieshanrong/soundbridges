package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SelfDirectedPracticeConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.SelfDirectedPracticeConfigPInyinDataStructure; 
import com.defaulttenant.soundbridges.service.entities.SelfDirectedPracticeConfigEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetSelfDirectedPracticeConfigDataByIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SelfDirectedPracticeConfigEntityService selfDirectedPracticeConfigEntityService;

    public SelfDirectedPracticeConfigPInyinDataStructure getSelfDirectedPracticeConfigDataById(Long id) {
        LambdaParamWrapper<SelfDirectedPracticeConfigEntity> SelfDirectedPracticeConfig = new LambdaParamWrapper<>(new SelfDirectedPracticeConfigEntity());
        SelfDirectedPracticeConfigPInyinDataStructure SelfDirectedPracticeConfigData = new SelfDirectedPracticeConfigPInyinDataStructure();
        SelfDirectedPracticeConfigPInyinDataStructure result = new SelfDirectedPracticeConfigPInyinDataStructure();
        SelfDirectedPracticeConfig.param = selfDirectedPracticeConfigEntityService.get(id); 
        SelfDirectedPracticeConfigData = Buildins.function().newWithInitiation(new SelfDirectedPracticeConfigPInyinDataStructure(), _bean1 -> {
    _bean1.type = SelfDirectedPracticeConfig.param.type; 
    _bean1.name = SelfDirectedPracticeConfig.param.name; 
    _bean1.pinyin = SelfDirectedPracticeConfig.param.pinyin; 
    _bean1.feedback = SelfDirectedPracticeConfig.param.feedback; 
    _bean1.picUrl = SelfDirectedPracticeConfig.param.picUrl; 
    _bean1.status = SelfDirectedPracticeConfig.param.status; 
    _bean1.id = SelfDirectedPracticeConfig.param.id; 
} ); 
        result = SelfDirectedPracticeConfigData; 
        return result;
    } 

}
