package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.SendSmsNewCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.SendSmsNewCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class SendSmsNewCustomizeController {

    @Autowired
    private SendSmsNewCustomizeService sendSmsNewCustomizeService;

    @PostMapping("/api/lcplogics/sendSmsNew")
    public void sendSmsNew(@RequestBody SendSmsNewCustomizeControllerDto body) throws Exception {
        sendSmsNewCustomizeService.sendSmsNew(body.getCode(), body.getGoodsName(), body.getPh());
    } 

}
