package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6B876D3C3EF95183DA74D01AD20F8656; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F7E51AC186A3E5291EAAD6CD2BDD8732; 
import com.defaulttenant.soundbridges.repository.GetPinyinSelfDirectedPracticeConfigByName2CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetPinyinSelfDirectedPracticeConfigByName2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetPinyinSelfDirectedPracticeConfigByName2CustomizeServiceMapper getPinyinSelfDirectedPracticeConfigByName2CustomizeServiceMapper;

    public AnonymousStructure_F7E51AC186A3E5291EAAD6CD2BDD8732 getPinyinSelfDirectedPracticeConfigByName2(String name) {
        List<AnonymousStructure_6B876D3C3EF95183DA74D01AD20F8656> variable1 = new ArrayList<>();
        AnonymousStructure_F7E51AC186A3E5291EAAD6CD2BDD8732 result = new AnonymousStructure_F7E51AC186A3E5291EAAD6CD2BDD8732();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("name:")).append(Buildins.function().toString(name)).toString()));
        variable1 = getPinyinSelfDirectedPracticeConfigByName2CustomizeServiceMapper.getAnonymousStructure_6B876D3C3EF95183DA74D01AD20F8656(name); 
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
