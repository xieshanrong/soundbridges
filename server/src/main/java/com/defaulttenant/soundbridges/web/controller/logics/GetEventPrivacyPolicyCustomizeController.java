package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetEventPrivacyPolicyCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetEventPrivacyPolicyCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetEventPrivacyPolicyCustomizeController {

    @Autowired
    private GetEventPrivacyPolicyCustomizeService getEventPrivacyPolicyCustomizeService;

    @PostMapping("/api/lcplogics/getEventPrivacyPolicy")
    public ApiReturn<String> getEventPrivacyPolicy(@RequestBody GetEventPrivacyPolicyCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getEventPrivacyPolicyCustomizeService.getEventPrivacyPolicy(body.getActivityId()));
    } 

}
