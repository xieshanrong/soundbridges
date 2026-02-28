package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetUserNotificationStatusCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetUserNotificationStatusCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetUserNotificationStatusCustomizeController {

    @Autowired
    private GetUserNotificationStatusCustomizeService getUserNotificationStatusCustomizeService;

    @PostMapping("/api/lcplogics/getUserNotificationStatus")
    public ApiReturn<Boolean> getUserNotificationStatus(@RequestBody GetUserNotificationStatusCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getUserNotificationStatusCustomizeService.getUserNotificationStatus(body.getActiveId()));
    } 

}
