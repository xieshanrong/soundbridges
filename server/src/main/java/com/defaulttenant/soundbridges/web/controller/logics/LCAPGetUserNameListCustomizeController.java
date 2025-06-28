package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetUserNameListCustomizeControllerDto; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetUserNameListCustomizeService; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPGetUserNameListCustomizeController {

    @Autowired
    private LCAPGetUserNameListCustomizeService lCAPGetUserNameListCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/userManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetUserNameList")
    public ApiReturn<List<String>> lCAPGetUserNameList(@RequestBody LCAPGetUserNameListCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetUserNameListCustomizeService.lCAPGetUserNameList(body.getUserName()));
    } 

}
