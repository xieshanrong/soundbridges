package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.BurialPointInforEntity; 
import com.defaulttenant.soundbridges.service.entities.BurialPointInforEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class AddBurialPointInformationCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private BurialPointInforEntityService burialPointInforEntityService;

    public String addBurialPointInformation(BurialPointInforEntity burialPointInforParm) {
        BurialPointInforEntity BurialPointInfor = new BurialPointInforEntity();
        String result = "";
        BurialPointInfor.userId = GlobalContext.getSessionVariable().currentUser.userId; 
        BurialPointInfor.poinType = burialPointInforParm.poinType; 
        BurialPointInfor.recordContent = burialPointInforParm.recordContent; 
        BurialPointInfor.remarks1 = burialPointInforParm.remarks1; 
        BurialPointInfor.remarks2 = burialPointInforParm.remarks2; 
        BurialPointInfor.remarks3 = burialPointInforParm.remarks3; 

        BurialPointInfor = burialPointInforEntityService.create(BurialPointInfor); 
        result = "success"; 
        return result;
    } 

}
