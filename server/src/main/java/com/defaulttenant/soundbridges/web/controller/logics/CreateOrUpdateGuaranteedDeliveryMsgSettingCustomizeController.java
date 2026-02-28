package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CreateOrUpdateGuaranteedDeliveryMsgSettingCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateOrUpdateGuaranteedDeliveryMsgSettingCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateOrUpdateGuaranteedDeliveryMsgSettingCustomizeController {

    @Autowired
    private CreateOrUpdateGuaranteedDeliveryMsgSettingCustomizeService createOrUpdateGuaranteedDeliveryMsgSettingCustomizeService;

    @PostMapping("/api/lcplogics/createOrUpdateGuaranteedDeliveryMsgSetting")
    public void createOrUpdateGuaranteedDeliveryMsgSetting(@RequestBody CreateOrUpdateGuaranteedDeliveryMsgSettingCustomizeControllerDto body) throws Exception {
        createOrUpdateGuaranteedDeliveryMsgSettingCustomizeService.createOrUpdateGuaranteedDeliveryMsgSetting(body.getGuaranteedDeliveryMsgSettingData());
    } 

}
