package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_39B12C31946D152C84359EF9FC05624D; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F41860F27DE2E41501FC2559A39EA308; 
import com.defaulttenant.soundbridges.repository.GetPhraseSelfDirectedPracticeConfigByName3CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetPhraseSelfDirectedPracticeConfigByName3CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetPhraseSelfDirectedPracticeConfigByName3CustomizeServiceMapper getPhraseSelfDirectedPracticeConfigByName3CustomizeServiceMapper;

    public AnonymousStructure_F41860F27DE2E41501FC2559A39EA308 getPhraseSelfDirectedPracticeConfigByName3(String name) {
        List<AnonymousStructure_39B12C31946D152C84359EF9FC05624D> variable1 = new ArrayList<>();
        AnonymousStructure_F41860F27DE2E41501FC2559A39EA308 result = new AnonymousStructure_F41860F27DE2E41501FC2559A39EA308();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("name:")).append(Buildins.function().toString(name)).toString()));
        variable1 = getPhraseSelfDirectedPracticeConfigByName3CustomizeServiceMapper.getAnonymousStructure_39B12C31946D152C84359EF9FC05624D(name); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("variable1:")).append(Buildins.function().toString(variable1)).toString()));
        if (Buildins.function().hasValue(variable1)) {
            if ((Buildins.function().equals(name, "ü"))) {
                result = Buildins.function().get(variable1, 1L).selfDirectedPracticeConfig; 
            } else if ((Buildins.function().equals(name, "ün"))) {
                result = Buildins.function().get(variable1, 1L).selfDirectedPracticeConfig; 
            } else {
                result = Buildins.function().listHead(variable1).selfDirectedPracticeConfig; 
            } 

        } else {
            result = null; 
        } 

        return result;
    } 

}
