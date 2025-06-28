package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetPermissionByRoleIdCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0BEDB0995BFCA53599844050FD259620; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetPermissionByRoleIdCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPGetPermissionByRoleIdCustomizeController {

    @Autowired
    private LCAPGetPermissionByRoleIdCustomizeService lCAPGetPermissionByRoleIdCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetPermissionByRoleId")
    public ApiReturn<AnonymousStructure_0BEDB0995BFCA53599844050FD259620> lCAPGetPermissionByRoleId(@RequestBody LCAPGetPermissionByRoleIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetPermissionByRoleIdCustomizeService.lCAPGetPermissionByRoleId(body.getRoleId(), body.getPage(), body.getSize()));
    } 

}
