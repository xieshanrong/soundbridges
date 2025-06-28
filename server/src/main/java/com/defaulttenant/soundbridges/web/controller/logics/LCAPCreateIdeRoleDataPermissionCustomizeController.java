package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.LCAPCreateIdeRoleDataPermissionCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPCreateIdeRoleDataPermissionCustomizeController {

    @Autowired
    private LCAPCreateIdeRoleDataPermissionCustomizeService lCAPCreateIdeRoleDataPermissionCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPCreateIdeRoleDataPermission")
    public ApiReturn<Long> lCAPCreateIdeRoleDataPermission() throws Exception {
        return ApiReturn.of(lCAPCreateIdeRoleDataPermissionCustomizeService.lCAPCreateIdeRoleDataPermission());
    } 

}
