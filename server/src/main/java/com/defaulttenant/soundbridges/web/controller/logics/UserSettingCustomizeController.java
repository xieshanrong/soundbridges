package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.UserSettingCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.UserSettingCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class UserSettingCustomizeController {

    @Autowired
    private UserSettingCustomizeService userSettingCustomizeService;

    @PostMapping("/api/lcplogics/userSetting")
    public void userSetting(@RequestBody UserSettingCustomizeControllerDto body) throws Exception {
        userSettingCustomizeService.userSetting(body.getSetFaceToFaceAsHome(), body.getAutoPlaySound());
    } 

}
