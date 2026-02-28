package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.TaskCompletionRewardCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.TaskCompletionRewardCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class TaskCompletionRewardCustomizeController {

    @Autowired
    private TaskCompletionRewardCustomizeService taskCompletionRewardCustomizeService;

    @PostMapping("/api/lcplogics/taskCompletionReward")
    public ApiReturn<Map<String, String>> taskCompletionReward(@RequestBody TaskCompletionRewardCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(taskCompletionRewardCustomizeService.taskCompletionReward(body.getTaskId(), body.getUserId(), body.getMaterialConfigId()));
    } 

}
