package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeController {

    @Autowired
    private LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeService lCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetMappingDeleteByRoleIdAndPermissionId")
    public void lCAPGetMappingDeleteByRoleIdAndPermissionId(@RequestBody LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeControllerDto body) throws Exception {
        lCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeService.lCAPGetMappingDeleteByRoleIdAndPermissionId(body.getRoleId(), body.getPermissionId());
    } 

}
