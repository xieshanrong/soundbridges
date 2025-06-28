package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsSettingEntity; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateOrUpdateVBCardSettingCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.service.logics.CreateOrUpdateVBCardSettingCustomizeService; 

@RestController
public class CreateOrUpdateVBCardSettingCustomizeController {

    @Autowired
    private CreateOrUpdateVBCardSettingCustomizeService createOrUpdateVBCardSettingCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/zsjTest/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/calling/0",rules = { })})
    @PostMapping("/api/lcplogics/createOrUpdateVBCardSetting")
    public ApiReturn<VideoBusinessCardsSettingEntity> createOrUpdateVBCardSetting(@RequestBody CreateOrUpdateVBCardSettingCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createOrUpdateVBCardSettingCustomizeService.createOrUpdateVBCardSetting(body.getSettingParam()));
    } 

}
