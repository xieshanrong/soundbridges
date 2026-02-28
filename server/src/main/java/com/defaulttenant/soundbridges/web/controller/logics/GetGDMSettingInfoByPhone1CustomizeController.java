package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F37680FD6B0716657AAC67620202E3B3; 
import com.defaulttenant.soundbridges.service.logics.GetGDMSettingInfoByPhone1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetGDMSettingInfoByPhone1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetGDMSettingInfoByPhone1CustomizeController {

    @Autowired
    private GetGDMSettingInfoByPhone1CustomizeService getGDMSettingInfoByPhone1CustomizeService;

    @PostMapping("/api/lcplogics/getGDMSettingInfoByPhone1")
    public ApiReturn<AnonymousStructure_F37680FD6B0716657AAC67620202E3B3> getGDMSettingInfoByPhone1(@RequestBody GetGDMSettingInfoByPhone1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getGDMSettingInfoByPhone1CustomizeService.getGDMSettingInfoByPhone1(body.getPhone()));
    } 

}
