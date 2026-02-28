package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetActivityStatusCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetActivityStatusCustomizeController {

    @Autowired
    private GetActivityStatusCustomizeService getActivityStatusCustomizeService;

    @PostMapping("/api/lcplogics/getActivityStatus")
    public ApiReturn<Map<String, String>> getActivityStatus() throws Exception {
        return ApiReturn.of(getActivityStatusCustomizeService.getActivityStatus());
    } 

}
