package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetActivityDisplayByUserIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetActivityDisplayByUserIdCustomizeController {

    @Autowired
    private GetActivityDisplayByUserIdCustomizeService getActivityDisplayByUserIdCustomizeService;

    @PostMapping("/api/lcplogics/getActivityDisplayByUserId")
    public ApiReturn<List<Map<String, Object>>> getActivityDisplayByUserId() throws Exception {
        return ApiReturn.of(getActivityDisplayByUserIdCustomizeService.getActivityDisplayByUserId());
    } 

}
