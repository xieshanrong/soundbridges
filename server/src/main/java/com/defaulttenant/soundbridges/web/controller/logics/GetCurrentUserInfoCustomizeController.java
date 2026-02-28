package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.UserInfoResultStructure; 
import com.defaulttenant.soundbridges.service.logics.GetCurrentUserInfoCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetCurrentUserInfoCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCurrentUserInfoCustomizeController {

    @Autowired
    private GetCurrentUserInfoCustomizeService getCurrentUserInfoCustomizeService;

    @PostMapping("/api/lcplogics/getCurrentUserInfo")
    public ApiReturn<UserInfoResultStructure> getCurrentUserInfo(@RequestBody GetCurrentUserInfoCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getCurrentUserInfoCustomizeService.getCurrentUserInfo(body.getUserId()));
    } 

}
