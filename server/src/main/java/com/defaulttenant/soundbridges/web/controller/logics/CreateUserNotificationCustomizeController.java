package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.UserBlessingPromptEntity; 
import com.defaulttenant.soundbridges.service.logics.CreateUserNotificationCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateUserNotificationCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateUserNotificationCustomizeController {

    @Autowired
    private CreateUserNotificationCustomizeService createUserNotificationCustomizeService;

    @PostMapping("/api/lcplogics/createUserNotification")
    public ApiReturn<UserBlessingPromptEntity> createUserNotification(@RequestBody CreateUserNotificationCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createUserNotificationCustomizeService.createUserNotification(body.getActiveId()));
    } 

}
