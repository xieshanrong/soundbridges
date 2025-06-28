package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.service.logics.GetGDMSettingInfoByPhoneCustomizeService; 
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgSettingEntity; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetGDMSettingInfoByPhoneCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetGDMSettingInfoByPhoneCustomizeController {

    @Autowired
    private GetGDMSettingInfoByPhoneCustomizeService getGDMSettingInfoByPhoneCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/tabList/preCall/0",rules = { })})
    @PostMapping("/api/lcplogics/getGDMSettingInfoByPhone")
    public ApiReturn<GuaranteedDeliveryMsgSettingEntity> getGDMSettingInfoByPhone(@RequestBody GetGDMSettingInfoByPhoneCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getGDMSettingInfoByPhoneCustomizeService.getGDMSettingInfoByPhone(body.getPhone()));
    } 

}
