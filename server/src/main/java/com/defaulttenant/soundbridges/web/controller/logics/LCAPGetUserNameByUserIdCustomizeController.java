package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetUserNameByUserIdCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetUserNameByUserIdCustomizeControllerDto; 

@RestController
public class LCAPGetUserNameByUserIdCustomizeController {

    @Autowired
    private LCAPGetUserNameByUserIdCustomizeService lCAPGetUserNameByUserIdCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/userManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetUserNameByUserId")
    public ApiReturn<String> lCAPGetUserNameByUserId(@RequestBody LCAPGetUserNameByUserIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetUserNameByUserIdCustomizeService.lCAPGetUserNameByUserId(body.getUserId()));
    } 

}
