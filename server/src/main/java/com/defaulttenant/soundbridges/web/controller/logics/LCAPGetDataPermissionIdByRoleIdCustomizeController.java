package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetDataPermissionIdByRoleIdCustomizeControllerDto; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetDataPermissionIdByRoleIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPGetDataPermissionIdByRoleIdCustomizeController {

    @Autowired
    private LCAPGetDataPermissionIdByRoleIdCustomizeService lCAPGetDataPermissionIdByRoleIdCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetDataPermissionIdByRoleId")
    public ApiReturn<List<Long>> lCAPGetDataPermissionIdByRoleId(@RequestBody LCAPGetDataPermissionIdByRoleIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetDataPermissionIdByRoleIdCustomizeService.lCAPGetDataPermissionIdByRoleId(body.getRoleId()));
    } 

}
