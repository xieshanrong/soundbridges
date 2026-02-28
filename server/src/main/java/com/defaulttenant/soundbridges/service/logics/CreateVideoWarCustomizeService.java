package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.VideoWarringTipEntity; 
import com.defaulttenant.soundbridges.service.entities.VideoWarringTipEntityService; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateVideoWarCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private VideoWarringTipEntityService videoWarringTipEntityService;

    public Boolean createVideoWar(VideoWarringTipEntity param1) {
        Boolean result = false;
        videoWarringTipEntityService.createOrUpdate(param1, null);
        result = true; 
        return result;
    } 

}
