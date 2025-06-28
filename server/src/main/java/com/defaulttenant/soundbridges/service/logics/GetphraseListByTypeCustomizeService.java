package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.enumeration.PhraseTypeEnum; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.GetphraseListByTypeCustomizeServiceMapper; 

@Service
public class GetphraseListByTypeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetphraseListByTypeCustomizeServiceMapper getphraseListByTypeCustomizeServiceMapper;

    public List<AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421> getphraseListByType(PhraseTypeEnum type) {
        List<AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421> result = new ArrayList<>();
        result = getphraseListByTypeCustomizeServiceMapper.getAnonymousStructure_D457FC1418209B77ECBF475BCAD4F421(type); 
        return result;
    } 

}
