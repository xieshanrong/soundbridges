package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.service.logics.LCAPCreateNormalUserCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPCreateNormalUserCustomizeControllerDto; 

@RestController
public class LCAPCreateNormalUserCustomizeController {

    @Autowired
    private LCAPCreateNormalUserCustomizeService lCAPCreateNormalUserCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/userManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPCreateNormalUser")
    public ApiReturn<Boolean> lCAPCreateNormalUser(@RequestBody LCAPCreateNormalUserCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPCreateNormalUserCustomizeService.lCAPCreateNormalUser(body.getUser()));
    } 

}
