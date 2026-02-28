package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.SendSmsNew1CustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.SendSmsNew1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class SendSmsNew1CustomizeController {

    @Autowired
    private SendSmsNew1CustomizeService sendSmsNew1CustomizeService;

    @PostMapping("/api/lcplogics/sendSmsNew1")
    public void sendSmsNew1(@RequestBody SendSmsNew1CustomizeControllerDto body) throws Exception {
        sendSmsNew1CustomizeService.sendSmsNew1(body.getCode(), body.getGoodsName(), body.getPh());
    } 

}
