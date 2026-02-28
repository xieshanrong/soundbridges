package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.CustomSubRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.CustomSubStructure; 
import com.defaulttenant.soundbridges.service.logics.CustomSubscriptionCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestHeader; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CustomSubscriptionController {

    @Autowired
    private CustomSubscriptionCustomizeService customSubscriptionCustomizeService;

    @PostMapping("/rest/customSubscription")
    public CustomSubRspStructure customSubscription(@RequestBody CustomSubStructure vo, @RequestHeader(required = true) String traceId, @RequestHeader(required = true) String timestamp) throws Exception {
        return customSubscriptionCustomizeService.customSubscription(vo, traceId, timestamp);
    } 

}
