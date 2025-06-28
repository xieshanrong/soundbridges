package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgSettingEntity; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.service.logics.CreateOrUpdateGDMSettingCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateOrUpdateGDMSettingCustomizeControllerDto; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class CreateOrUpdateGDMSettingCustomizeController {

    @Autowired
    private CreateOrUpdateGDMSettingCustomizeService createOrUpdateGDMSettingCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/zsjTest/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/preCall/0",rules = { })})
    @PostMapping("/api/lcplogics/createOrUpdateGDMSetting")
    public ApiReturn<GuaranteedDeliveryMsgSettingEntity> createOrUpdateGDMSetting(@RequestBody CreateOrUpdateGDMSettingCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createOrUpdateGDMSettingCustomizeService.createOrUpdateGDMSetting(body.getSettingParam()));
    } 

}
