package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetActivityDisplayCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetActivityDisplayCustomizeController {

    @Autowired
    private GetActivityDisplayCustomizeService getActivityDisplayCustomizeService;

    @PostMapping("/api/lcplogics/getActivityDisplay")
    public ApiReturn<List<Map<String, Object>>> getActivityDisplay() throws Exception {
        return ApiReturn.of(getActivityDisplayCustomizeService.getActivityDisplay());
    } 

}
