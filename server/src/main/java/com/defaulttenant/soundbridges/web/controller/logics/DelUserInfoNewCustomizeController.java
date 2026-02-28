package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.DelUserInfoNewCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.DelUserInfoNewCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DelUserInfoNewCustomizeController {

    @Autowired
    private DelUserInfoNewCustomizeService delUserInfoNewCustomizeService;

    @PostMapping("/api/lcplogics/delUserInfoNew")
    public void delUserInfoNew(@RequestBody DelUserInfoNewCustomizeControllerDto body) throws Exception {
        delUserInfoNewCustomizeService.delUserInfoNew(body.getCancelReason(), body.getCancelSource());
    } 

}
