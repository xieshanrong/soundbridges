package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.ActivityResourceAllocationEntity; 
import com.defaulttenant.soundbridges.service.logics.ActivityResourceAllocationCreateNewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.ActivityResourceAllocationCreateNewCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class ActivityResourceAllocationCreateNewCustomizeController {

    @Autowired
    private ActivityResourceAllocationCreateNewCustomizeService activityResourceAllocationCreateNewCustomizeService;

    @PostMapping("/api/lcplogics/activityResourceAllocationCreateNew")
    public ApiReturn<ActivityResourceAllocationEntity> activityResourceAllocationCreateNew(@RequestBody ActivityResourceAllocationCreateNewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(activityResourceAllocationCreateNewCustomizeService.activityResourceAllocationCreateNew(body.getActivityResourceAllocation()));
    } 

}
