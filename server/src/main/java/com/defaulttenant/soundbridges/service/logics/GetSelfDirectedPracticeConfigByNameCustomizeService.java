package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SelfDirectedPracticeConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B64BD634914AA4A9A5A1160167087986; 
import com.defaulttenant.soundbridges.repository.GetSelfDirectedPracticeConfigByNameCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetSelfDirectedPracticeConfigByNameCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetSelfDirectedPracticeConfigByNameCustomizeServiceMapper getSelfDirectedPracticeConfigByNameCustomizeServiceMapper;

    public SelfDirectedPracticeConfigEntity getSelfDirectedPracticeConfigByName(String name) {
        List<AnonymousStructure_B64BD634914AA4A9A5A1160167087986> variable1 = new ArrayList<>();
        SelfDirectedPracticeConfigEntity result = new SelfDirectedPracticeConfigEntity();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("name:")).append(Buildins.function().toString(name)).toString()));
        variable1 = getSelfDirectedPracticeConfigByNameCustomizeServiceMapper.getAnonymousStructure_B64BD634914AA4A9A5A1160167087986(name); 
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
