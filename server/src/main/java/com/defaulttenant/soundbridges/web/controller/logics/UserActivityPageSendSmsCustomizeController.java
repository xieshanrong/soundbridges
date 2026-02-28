package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.UserActivityPageSendSmsCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.UserActivityPageSendSmsCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class UserActivityPageSendSmsCustomizeController {

    @Autowired
    private UserActivityPageSendSmsCustomizeService userActivityPageSendSmsCustomizeService;

    @PostMapping("/api/lcplogics/UserActivityPageSendSms")
    public void userActivityPageSendSms(@RequestBody UserActivityPageSendSmsCustomizeControllerDto body) throws Exception {
        userActivityPageSendSmsCustomizeService.userActivityPageSendSms(body.getCode(), body.getGoodsName(), body.getPh(), body.getUserId(), body.getTempId());
    } 

}
