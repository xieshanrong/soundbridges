package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CreateOrUpdateVideoBusinessCardsSettingCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateOrUpdateVideoBusinessCardsSettingCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateOrUpdateVideoBusinessCardsSettingCustomizeController {

    @Autowired
    private CreateOrUpdateVideoBusinessCardsSettingCustomizeService createOrUpdateVideoBusinessCardsSettingCustomizeService;

    @PostMapping("/api/lcplogics/createOrUpdateVideoBusinessCardsSetting")
    public void createOrUpdateVideoBusinessCardsSetting(@RequestBody CreateOrUpdateVideoBusinessCardsSettingCustomizeControllerDto body) throws Exception {
        createOrUpdateVideoBusinessCardsSettingCustomizeService.createOrUpdateVideoBusinessCardsSetting(body.getVideoBusinessCardsSettingData());
    } 

}
