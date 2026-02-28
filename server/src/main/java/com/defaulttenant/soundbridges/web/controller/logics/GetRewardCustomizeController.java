package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetRewardCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetRewardCustomizeController {

    @Autowired
    private GetRewardCustomizeService getRewardCustomizeService;

    @PostMapping("/api/lcplogics/getReward")
    public ApiReturn<Map<String, Object>> getReward() throws Exception {
        return ApiReturn.of(getRewardCustomizeService.getReward());
    } 

}
