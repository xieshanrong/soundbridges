package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.NewCallSubscriptionCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.NewCallSubscriptionCustomizeControllerDto; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfNewCallsubscriptionStructure; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class NewCallSubscriptionCustomizeController {

    @Autowired
    private NewCallSubscriptionCustomizeService newCallSubscriptionCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/dashboard/orderOrUnsubscribePage/0",rules = { })})
    @PostMapping("/api/lcplogics/newCallSubscription")
    public ApiReturn<ApiReturnOfNewCallsubscriptionStructure> newCallSubscription(@RequestBody NewCallSubscriptionCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(newCallSubscriptionCustomizeService.newCallSubscription(body.getPh()));
    } 

}
