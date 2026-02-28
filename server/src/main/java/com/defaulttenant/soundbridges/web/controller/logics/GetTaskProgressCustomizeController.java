package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetTaskProgressCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetTaskProgressCustomizeController {

    @Autowired
    private GetTaskProgressCustomizeService getTaskProgressCustomizeService;

    @PostMapping("/api/lcplogics/getTaskProgress")
    public ApiReturn<List<Map<String, Object>>> getTaskProgress() throws Exception {
        return ApiReturn.of(getTaskProgressCustomizeService.getTaskProgress());
    } 

}
