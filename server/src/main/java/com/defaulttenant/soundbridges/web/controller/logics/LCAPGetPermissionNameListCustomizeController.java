package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetPermissionNameListCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.validation.ValidationRule; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetPermissionNameListCustomizeService; 

@RestController
public class LCAPGetPermissionNameListCustomizeController {

    @Autowired
    private LCAPGetPermissionNameListCustomizeService lCAPGetPermissionNameListCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/permissionManagement/0",rules = { @ValidationRule(value = "maxLength",targetName = "body.permissionName",argvs = "{\"max\":50}",errorMsg = "")})})
    @PostMapping("/api/lcplogics/LCAPGetPermissionNameList")
    public ApiReturn<List<String>> lCAPGetPermissionNameList(@RequestBody LCAPGetPermissionNameListCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetPermissionNameListCustomizeService.lCAPGetPermissionNameList(body.getPermissionName()));
    } 

}
