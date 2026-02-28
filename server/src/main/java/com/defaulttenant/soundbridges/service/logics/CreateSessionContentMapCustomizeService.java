package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SingleSessionMappingEntity; 
import com.defaulttenant.soundbridges.service.entities.SingleSessionMappingEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateSessionContentMapCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SingleSessionMappingEntityService singleSessionMappingEntityService;

    public Boolean createSessionContentMap(SingleSessionMappingEntity param1) {
        Boolean result = false;
        param1.userId = GlobalContext.getSessionVariable().currentUser.userId; 
        singleSessionMappingEntityService.create(param1);
        result = true; 
        return result;
    } 

}
