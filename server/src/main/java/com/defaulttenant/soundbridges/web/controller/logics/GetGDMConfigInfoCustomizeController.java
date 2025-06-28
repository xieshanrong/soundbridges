package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgConfigEntity; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.service.logics.GetGDMConfigInfoCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetGDMConfigInfoCustomizeController {

    @Autowired
    private GetGDMConfigInfoCustomizeService getGDMConfigInfoCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/tabList/preCall/0",rules = { })})
    @PostMapping("/api/lcplogics/getGDMConfigInfo")
    public ApiReturn<List<GuaranteedDeliveryMsgConfigEntity>> getGDMConfigInfo() throws Exception {
        return ApiReturn.of(getGDMConfigInfoCustomizeService.getGDMConfigInfo());
    } 

}
