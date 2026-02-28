package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetUserResourcesLogicCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetUserResourcesCustomizeService lCAPGetUserResourcesCustomizeService;

    public void getUserResourcesLogic() {
        lCAPGetUserResourcesCustomizeService.lCAPGetUserResources(GlobalContext.getSessionVariable().currentUser.userId);
        return ;
    } 

}
