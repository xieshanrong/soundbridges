package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CheckTaskExistRewardCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CheckTaskExistRewardCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CheckTaskExistRewardCustomizeController {

    @Autowired
    private CheckTaskExistRewardCustomizeService checkTaskExistRewardCustomizeService;

    @PostMapping("/api/lcplogics/checkTaskExistReward")
    public ApiReturn<Map<String, String>> checkTaskExistReward(@RequestBody CheckTaskExistRewardCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(checkTaskExistRewardCustomizeService.checkTaskExistReward(body.getTaskId(), body.getMaterialConfigId(), body.getUserId()));
    } 

}
