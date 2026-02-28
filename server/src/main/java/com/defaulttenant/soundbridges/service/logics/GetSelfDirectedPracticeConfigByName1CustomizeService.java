package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_83F9255884B17045204AE9CC73E57DD2; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AC74223620DB7B336565C62D383911BB; 
import com.defaulttenant.soundbridges.repository.GetSelfDirectedPracticeConfigByName1CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetSelfDirectedPracticeConfigByName1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetSelfDirectedPracticeConfigByName1CustomizeServiceMapper getSelfDirectedPracticeConfigByName1CustomizeServiceMapper;

    public AnonymousStructure_AC74223620DB7B336565C62D383911BB getSelfDirectedPracticeConfigByName1(String name) {
        List<AnonymousStructure_83F9255884B17045204AE9CC73E57DD2> variable1 = new ArrayList<>();
        AnonymousStructure_AC74223620DB7B336565C62D383911BB result = new AnonymousStructure_AC74223620DB7B336565C62D383911BB();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("name:")).append(Buildins.function().toString(name)).toString()));
        variable1 = getSelfDirectedPracticeConfigByName1CustomizeServiceMapper.getAnonymousStructure_83F9255884B17045204AE9CC73E57DD2(name); 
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
