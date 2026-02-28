package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.WxLoginParamStructure; 
import com.defaulttenant.soundbridges.service.logics.AddUserInfoLoginComponentCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AddUserInfoLoginComponentCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AddUserInfoLoginComponentCustomizeController {

    @Autowired
    private AddUserInfoLoginComponentCustomizeService addUserInfoLoginComponentCustomizeService;

    @PostMapping("/api/lcplogics/addUserInfoLoginComponent")
    public ApiReturn<WxLoginParamStructure> addUserInfoLoginComponent(@RequestBody AddUserInfoLoginComponentCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(addUserInfoLoginComponentCustomizeService.addUserInfoLoginComponent(body.getUserInfo(), body.getCode()));
    } 

}
