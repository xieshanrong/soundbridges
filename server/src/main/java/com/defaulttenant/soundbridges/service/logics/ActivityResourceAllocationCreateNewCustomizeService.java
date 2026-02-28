package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceAllocationEntity; 
import com.defaulttenant.soundbridges.service.entities.ActivityResourceAllocationEntityService; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ActivityResourceAllocationCreateNewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ActivityResourceAllocationEntityService activityResourceAllocationEntityService;

    public ActivityResourceAllocationEntity activityResourceAllocationCreateNew(ActivityResourceAllocationEntity activityResourceAllocation) {
        ActivityResourceAllocationEntity result = new ActivityResourceAllocationEntity();
        activityResourceAllocation = activityResourceAllocationEntityService.create(activityResourceAllocation); 
        result = activityResourceAllocation; 
        return result;
    } 

}
