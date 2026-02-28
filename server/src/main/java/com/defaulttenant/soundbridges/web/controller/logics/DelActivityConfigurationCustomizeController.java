package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.aspect.LogicAspect; 
import com.defaulttenant.soundbridges.service.logics.DelActivityConfigurationCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.DelActivityConfigurationCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DelActivityConfigurationCustomizeController {

    @Autowired
    private DelActivityConfigurationCustomizeService delActivityConfigurationCustomizeService;

    @LogicAspect
    @PostMapping("/api/lcplogics/delActivityConfiguration")
    public void delActivityConfiguration(@RequestBody DelActivityConfigurationCustomizeControllerDto body) throws Exception {
        delActivityConfigurationCustomizeService.delActivityConfiguration(body.getActivityId());
    } 

}
