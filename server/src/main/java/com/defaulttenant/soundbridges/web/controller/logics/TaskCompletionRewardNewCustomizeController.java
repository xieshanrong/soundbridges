package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.TaskCompletionRewardNewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.TaskCompletionRewardNewCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class TaskCompletionRewardNewCustomizeController {

    @Autowired
    private TaskCompletionRewardNewCustomizeService taskCompletionRewardNewCustomizeService;

    @PostMapping("/api/lcplogics/taskCompletionRewardNew")
    public ApiReturn<Map<String, String>> taskCompletionRewardNew(@RequestBody TaskCompletionRewardNewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(taskCompletionRewardNewCustomizeService.taskCompletionRewardNew(body.getTaskId(), body.getUserId(), body.getMaterialConfigId(), body.getIsrId()));
    } 

}
