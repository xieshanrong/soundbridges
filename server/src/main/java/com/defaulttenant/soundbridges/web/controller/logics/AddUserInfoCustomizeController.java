package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.WxLoginParamStructure; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.service.logics.AddUserInfoCustomizeService; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AddUserInfoCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class AddUserInfoCustomizeController {

    @Autowired
    private AddUserInfoCustomizeService addUserInfoCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/tabList/textIndex/0",rules = { }),@ValidationRuleGroup(value = "/m/index/textdetail/0",rules = { }),@ValidationRuleGroup(value = "/zsjTest/0",rules = { })})
    @PostMapping("/api/lcplogics/addUserInfo")
    public ApiReturn<WxLoginParamStructure> addUserInfo(@RequestBody AddUserInfoCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(addUserInfoCustomizeService.addUserInfo(body.getUserInfo()));
    } 

}
