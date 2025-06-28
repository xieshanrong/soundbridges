package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421; 
import com.defaulttenant.soundbridges.repository.GetSelfDirectedPracticeConfigByNameCustomizeServiceMapper; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.domain.entities.SelfDirectedPracticeConfigEntity; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetSelfDirectedPracticeConfigByNameCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetSelfDirectedPracticeConfigByNameCustomizeServiceMapper getSelfDirectedPracticeConfigByNameCustomizeServiceMapper;

    public SelfDirectedPracticeConfigEntity getSelfDirectedPracticeConfigByName(String name) {
        List<AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421> variable1 = new ArrayList<>();
        SelfDirectedPracticeConfigEntity result = new SelfDirectedPracticeConfigEntity();
        variable1 = getSelfDirectedPracticeConfigByNameCustomizeServiceMapper.getAnonymousStructure_D457FC1418209B77ECBF475BCAD4F421(name); 
        if (CommonFunctionUtil.hasValue(variable1)) {
            result = CommonFunctionUtil.listHead(variable1).selfDirectedPracticeConfig; 
        } else {
            result = null; 
        } 

        return result;
    } 

}
