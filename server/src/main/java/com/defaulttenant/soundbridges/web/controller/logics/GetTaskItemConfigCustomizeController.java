package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9; 
import com.defaulttenant.soundbridges.service.logics.GetTaskItemConfigCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetTaskItemConfigCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetTaskItemConfigCustomizeController {

    @Autowired
    private GetTaskItemConfigCustomizeService getTaskItemConfigCustomizeService;

    @PostMapping("/api/lcplogics/getTaskItemConfig")
    public ApiReturn<List<AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9>> getTaskItemConfig(@RequestBody GetTaskItemConfigCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getTaskItemConfigCustomizeService.getTaskItemConfig(body.getActivityId()));
    } 

}
