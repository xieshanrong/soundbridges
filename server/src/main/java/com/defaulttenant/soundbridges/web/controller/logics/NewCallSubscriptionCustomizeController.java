package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfNewCallsubscriptionStructure; 
import com.defaulttenant.soundbridges.service.logics.NewCallSubscriptionCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.NewCallSubscriptionCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class NewCallSubscriptionCustomizeController {

    @Autowired
    private NewCallSubscriptionCustomizeService newCallSubscriptionCustomizeService;

    @PostMapping("/api/lcplogics/newCallSubscription")
    public ApiReturn<ApiReturnOfNewCallsubscriptionStructure> newCallSubscription(@RequestBody NewCallSubscriptionCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(newCallSubscriptionCustomizeService.newCallSubscription(body.getPh()));
    } 

}
