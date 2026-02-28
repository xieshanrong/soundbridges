package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetActivityDisplayByUserIdNewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetActivityDisplayByUserIdNewCustomizeController {

    @Autowired
    private GetActivityDisplayByUserIdNewCustomizeService getActivityDisplayByUserIdNewCustomizeService;

    @PostMapping("/api/lcplogics/getActivityDisplayByUserIdNew")
    public ApiReturn<List<Map<String, Object>>> getActivityDisplayByUserIdNew() throws Exception {
        return ApiReturn.of(getActivityDisplayByUserIdNewCustomizeService.getActivityDisplayByUserIdNew());
    } 

}
