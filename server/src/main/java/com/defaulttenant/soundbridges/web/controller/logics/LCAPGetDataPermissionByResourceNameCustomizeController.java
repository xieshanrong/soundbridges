package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDataPermission; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetDataPermissionByResourceNameCustomizeControllerDto; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetDataPermissionByResourceNameCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPGetDataPermissionByResourceNameCustomizeController {

    @Autowired
    private LCAPGetDataPermissionByResourceNameCustomizeService lCAPGetDataPermissionByResourceNameCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/1",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetDataPermissionByResourceName")
    public ApiReturn<LCAPDataPermission> lCAPGetDataPermissionByResourceName(@RequestBody LCAPGetDataPermissionByResourceNameCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetDataPermissionByResourceNameCustomizeService.lCAPGetDataPermissionByResourceName(body.getResourceName(), body.getResourceType(), body.getRoleId()));
    } 

}
