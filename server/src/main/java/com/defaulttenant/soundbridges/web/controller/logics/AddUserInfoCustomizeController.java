package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.WxLoginParamStructure; 
import com.defaulttenant.soundbridges.service.logics.AddUserInfoCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AddUserInfoCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AddUserInfoCustomizeController {

    @Autowired
    private AddUserInfoCustomizeService addUserInfoCustomizeService;

    @PostMapping("/api/lcplogics/addUserInfo")
    public ApiReturn<WxLoginParamStructure> addUserInfo(@RequestBody AddUserInfoCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(addUserInfoCustomizeService.addUserInfo(body.getUserInfo()));
    } 

}
