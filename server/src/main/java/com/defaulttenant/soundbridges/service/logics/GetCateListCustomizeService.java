package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.GetCateListCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD; 

@Service
public class GetCateListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCateListCustomizeServiceMapper getCateListCustomizeServiceMapper;

    public List<AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD> getCateList() {
        List<AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD> result = new ArrayList<>();
        result = getCateListCustomizeServiceMapper.getAnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD(); 
        return result;
    } 

}
