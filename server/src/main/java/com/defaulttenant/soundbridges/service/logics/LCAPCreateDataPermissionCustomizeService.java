package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDataPermission; 
import com.defaulttenant.soundbridges.service.entities.LCAPDataPermissionService; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPCreateDataPermissionCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPDataPermissionService lCAPDataPermissionService;

    public LCAPDataPermission lCAPCreateDataPermission(LCAPDataPermission dataPermission) {
        LCAPDataPermission result = new LCAPDataPermission();
        result = lCAPDataPermissionService.createOrUpdate(dataPermission, null); 
        return result;
    } 

}
