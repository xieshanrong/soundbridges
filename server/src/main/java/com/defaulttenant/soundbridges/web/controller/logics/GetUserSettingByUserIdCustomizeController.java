package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.UserSettingEntity; 
import com.defaulttenant.soundbridges.service.logics.GetUserSettingByUserIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetUserSettingByUserIdCustomizeController {

    @Autowired
    private GetUserSettingByUserIdCustomizeService getUserSettingByUserIdCustomizeService;

    @PostMapping("/api/lcplogics/getUserSettingByUserId")
    public ApiReturn<UserSettingEntity> getUserSettingByUserId() throws Exception {
        return ApiReturn.of(getUserSettingByUserIdCustomizeService.getUserSettingByUserId());
    } 

}
