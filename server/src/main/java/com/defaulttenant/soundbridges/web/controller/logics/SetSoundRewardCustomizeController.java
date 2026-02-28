package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.SetSoundRewardCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.SetSoundRewardCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class SetSoundRewardCustomizeController {

    @Autowired
    private SetSoundRewardCustomizeService setSoundRewardCustomizeService;

    @PostMapping("/api/lcplogics/setSoundReward")
    public ApiReturn<Map<String, String>> setSoundReward(@RequestBody SetSoundRewardCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(setSoundRewardCustomizeService.setSoundReward(body.getTaskId(), body.getUserId(), body.getMaterialConfigId()));
    } 

}
