package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421; 
import com.defaulttenant.soundbridges.domain.enumeration.SelfDirectedPracticeTypeEnum; 
import java.util.List; 
import com.defaulttenant.soundbridges.repository.GetphraseListByType1CustomizeServiceMapper; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetphraseListByType1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetphraseListByType1CustomizeServiceMapper getphraseListByType1CustomizeServiceMapper;

    public List<AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421> getphraseListByType1(SelfDirectedPracticeTypeEnum type) {
        List<AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421> result = new ArrayList<>();
        result = getphraseListByType1CustomizeServiceMapper.getAnonymousStructure_D457FC1418209B77ECBF475BCAD4F421(type); 
        return result;
    } 

}
