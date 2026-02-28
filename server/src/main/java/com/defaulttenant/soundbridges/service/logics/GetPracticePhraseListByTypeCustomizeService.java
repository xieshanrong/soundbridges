package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.SelfDirectedPracticeTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B64BD634914AA4A9A5A1160167087986; 
import com.defaulttenant.soundbridges.repository.GetPracticePhraseListByTypeCustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetPracticePhraseListByTypeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetPracticePhraseListByTypeCustomizeServiceMapper getPracticePhraseListByTypeCustomizeServiceMapper;

    public List<AnonymousStructure_B64BD634914AA4A9A5A1160167087986> getPracticePhraseListByType(SelfDirectedPracticeTypeEnum type) {
        List<AnonymousStructure_B64BD634914AA4A9A5A1160167087986> result = new ArrayList<>();
        result = getPracticePhraseListByTypeCustomizeServiceMapper.getAnonymousStructure_B64BD634914AA4A9A5A1160167087986(type); 
        return result;
    } 

}
