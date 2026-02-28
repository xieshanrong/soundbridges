package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SessionContentAIEntity; 
import com.defaulttenant.soundbridges.service.entities.SessionContentAIEntityService; 
import java.util.Arrays; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class PutSessionContentAICustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SessionContentAIEntityService sessionContentAIEntityService;

    public Boolean putSessionContentAI(SessionContentAIEntity param1) {
        SessionContentAIEntity variable1 = new SessionContentAIEntity();
        Boolean result = false;
        variable1 = sessionContentAIEntityService.update(param1, Arrays.asList("id", "content")); 
        result = true; 
        return result;
    } 

}
