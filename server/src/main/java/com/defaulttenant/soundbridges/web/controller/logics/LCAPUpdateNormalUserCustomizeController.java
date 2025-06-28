package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPUpdateNormalUserCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.validation.ValidationRule; 
import com.defaulttenant.soundbridges.service.logics.LCAPUpdateNormalUserCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPUpdateNormalUserCustomizeController {

    @Autowired
    private LCAPUpdateNormalUserCustomizeService lCAPUpdateNormalUserCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/userManagement/0",rules = { @ValidationRule(value = "maxLength",targetName = "body.user.displayName",argvs = "{\"max\":50}",errorMsg = ""),@ValidationRule(value = "filled",targetName = "body.user.password",argvs = "",errorMsg = "新密码不得为空"),@ValidationRule(value = "rangeLength",targetName = "body.user.password",argvs = "{\"min\":8,\"max\":12}",errorMsg = ""),@ValidationRule(value = "^azAZ09-_$",targetName = "body.user.password",argvs = "",errorMsg = "")}),@ValidationRuleGroup(value = "/permissionCenter/userManagement/1",rules = { })})
    @PostMapping("/api/lcplogics/LCAPUpdateNormalUser")
    public ApiReturn<Boolean> lCAPUpdateNormalUser(@RequestBody LCAPUpdateNormalUserCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPUpdateNormalUserCustomizeService.lCAPUpdateNormalUser(body.getUser(), body.getIsUpdate()));
    } 

}
