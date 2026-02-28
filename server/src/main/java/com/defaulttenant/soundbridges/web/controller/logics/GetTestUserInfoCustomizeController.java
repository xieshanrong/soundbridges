package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetTestUserInfoCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetTestUserInfoCustomizeController {

    @Autowired
    private GetTestUserInfoCustomizeService getTestUserInfoCustomizeService;

    @PostMapping("/api/lcplogics/getTestUserInfo")
    public ApiReturn<Map<String, String>> getTestUserInfo() throws Exception {
        return ApiReturn.of(getTestUserInfoCustomizeService.getTestUserInfo());
    } 

}
