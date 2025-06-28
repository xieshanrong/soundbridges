package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetRoleNameListCustomizeService; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.validation.ValidationRule; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetRoleNameListCustomizeControllerDto; 

@RestController
public class LCAPGetRoleNameListCustomizeController {

    @Autowired
    private LCAPGetRoleNameListCustomizeService lCAPGetRoleNameListCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { @ValidationRule(value = "maxLength",targetName = "body.roleName",argvs = "{\"max\":50}",errorMsg = "")})})
    @PostMapping("/api/lcplogics/LCAPGetRoleNameList")
    public ApiReturn<List<String>> lCAPGetRoleNameList(@RequestBody LCAPGetRoleNameListCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetRoleNameListCustomizeService.lCAPGetRoleNameList(body.getRoleName()));
    } 

}
