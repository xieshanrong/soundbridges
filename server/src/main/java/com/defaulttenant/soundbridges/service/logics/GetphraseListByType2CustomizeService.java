package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.PhraseTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_39B12C31946D152C84359EF9FC05624D; 
import com.defaulttenant.soundbridges.repository.GetphraseListByType2CustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetphraseListByType2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetphraseListByType2CustomizeServiceMapper getphraseListByType2CustomizeServiceMapper;

    public List<AnonymousStructure_39B12C31946D152C84359EF9FC05624D> getphraseListByType2(PhraseTypeEnum type) {
        List<AnonymousStructure_39B12C31946D152C84359EF9FC05624D> result = new ArrayList<>();
        result = getphraseListByType2CustomizeServiceMapper.getAnonymousStructure_39B12C31946D152C84359EF9FC05624D(type); 
        return result;
    } 

}
