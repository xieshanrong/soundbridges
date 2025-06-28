package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsSettingEntity; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetVBCardSettingInfoByPhoneCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.service.logics.GetVBCardSettingInfoByPhoneCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetVBCardSettingInfoByPhoneCustomizeController {

    @Autowired
    private GetVBCardSettingInfoByPhoneCustomizeService getVBCardSettingInfoByPhoneCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/tabList/calling/0",rules = { })})
    @PostMapping("/api/lcplogics/getVBCardSettingInfoByPhone")
    public ApiReturn<VideoBusinessCardsSettingEntity> getVBCardSettingInfoByPhone(@RequestBody GetVBCardSettingInfoByPhoneCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getVBCardSettingInfoByPhoneCustomizeService.getVBCardSettingInfoByPhone(body.getPhone()));
    } 

}
