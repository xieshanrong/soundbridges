package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9; 
import com.defaulttenant.soundbridges.service.logics.ActivityTaskListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class ActivityTaskListCustomizeController {

    @Autowired
    private ActivityTaskListCustomizeService activityTaskListCustomizeService;

    @PostMapping("/api/lcplogics/activityTaskList")
    public ApiReturn<List<AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9>> activityTaskList() throws Exception {
        return ApiReturn.of(activityTaskListCustomizeService.activityTaskList());
    } 

}
