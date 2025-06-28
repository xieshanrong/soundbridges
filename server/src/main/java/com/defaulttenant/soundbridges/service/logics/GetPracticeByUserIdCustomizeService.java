package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7758404A978E8009067789E39F1B8AD3; 
import java.util.List; 
import com.defaulttenant.soundbridges.repository.GetPracticeByUserIdCustomizeServiceMapper; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetPracticeByUserIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetPracticeByUserIdCustomizeServiceMapper getPracticeByUserIdCustomizeServiceMapper;

    public List<AnonymousStructure_7758404A978E8009067789E39F1B8AD3> getPracticeByUserId(String userID) {
        List<AnonymousStructure_7758404A978E8009067789E39F1B8AD3> result = new ArrayList<>();
        result = getPracticeByUserIdCustomizeServiceMapper.getAnonymousStructure_7758404A978E8009067789E39F1B8AD3(userID); 
        return result;
    } 

}
