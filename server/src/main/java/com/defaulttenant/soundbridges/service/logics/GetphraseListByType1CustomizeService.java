package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.PhraseTypeEnum; 
import com.defaulttenant.soundbridges.repository.GetphraseListByType1CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetphraseListByType1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetphraseListByType1CustomizeServiceMapper getphraseListByType1CustomizeServiceMapper;

    public Long getphraseListByType1(PhraseTypeEnum type) {
        Long result = 0L;
        result = Buildins.function().length(getphraseListByType1CustomizeServiceMapper.getAnonymousStructure_B64BD634914AA4A9A5A1160167087986(type)); 
        return result;
    } 

}
