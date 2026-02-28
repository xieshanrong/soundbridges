package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F37680FD6B0716657AAC67620202E3B3; 
import com.defaulttenant.soundbridges.service.logics.GetVBCardSettingInfoByPhone1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetVBCardSettingInfoByPhone1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetVBCardSettingInfoByPhone1CustomizeController {

    @Autowired
    private GetVBCardSettingInfoByPhone1CustomizeService getVBCardSettingInfoByPhone1CustomizeService;

    @PostMapping("/api/lcplogics/getVBCardSettingInfoByPhone1")
    public ApiReturn<AnonymousStructure_F37680FD6B0716657AAC67620202E3B3> getVBCardSettingInfoByPhone1(@RequestBody GetVBCardSettingInfoByPhone1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getVBCardSettingInfoByPhone1CustomizeService.getVBCardSettingInfoByPhone1(body.getPhone()));
    } 

}
