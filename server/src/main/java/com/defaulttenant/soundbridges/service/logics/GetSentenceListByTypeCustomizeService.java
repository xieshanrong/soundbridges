package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.SentenceTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B64BD634914AA4A9A5A1160167087986; 
import com.defaulttenant.soundbridges.repository.GetSentenceListByTypeCustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetSentenceListByTypeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetSentenceListByTypeCustomizeServiceMapper getSentenceListByTypeCustomizeServiceMapper;

    public List<AnonymousStructure_B64BD634914AA4A9A5A1160167087986> getSentenceListByType(SentenceTypeEnum type) {
        List<AnonymousStructure_B64BD634914AA4A9A5A1160167087986> result = new ArrayList<>();
        result = getSentenceListByTypeCustomizeServiceMapper.getAnonymousStructure_B64BD634914AA4A9A5A1160167087986(type); 
        return result;
    } 

}
