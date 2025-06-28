package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDataPermission; 
import com.defaulttenant.soundbridges.service.entities.LCAPDataPermissionService; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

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
