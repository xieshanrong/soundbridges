package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetConnectionIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.example.demo.cust.MessageRsp; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetConnectionIdCustomizeController {

    @Autowired
    private GetConnectionIdCustomizeService getConnectionIdCustomizeService;

    @PostMapping("/api/lcplogics/getConnectionId")
    public ApiReturn<MessageRsp> getConnectionId() throws Exception {
        return ApiReturn.of(getConnectionIdCustomizeService.getConnectionId());
    } 

}
