package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9005ECF93EE5718CB9242E631086B05B; 
import com.defaulttenant.soundbridges.repository.GetPracticeByUserIdCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetPracticeByUserIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetPracticeByUserIdCustomizeServiceMapper getPracticeByUserIdCustomizeServiceMapper;

    public List<AnonymousStructure_9005ECF93EE5718CB9242E631086B05B> getPracticeByUserId() {
        List<AnonymousStructure_9005ECF93EE5718CB9242E631086B05B> result = new ArrayList<>();
        result = getPracticeByUserIdCustomizeServiceMapper.getAnonymousStructure_9005ECF93EE5718CB9242E631086B05B(GlobalContext.getSessionVariable().currentUser); 
        return result;
    } 

}
