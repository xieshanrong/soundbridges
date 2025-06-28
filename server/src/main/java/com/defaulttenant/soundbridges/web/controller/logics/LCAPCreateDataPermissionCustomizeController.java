package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.LCAPCreateDataPermissionCustomizeService; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDataPermission; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPCreateDataPermissionCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPCreateDataPermissionCustomizeController {

    @Autowired
    private LCAPCreateDataPermissionCustomizeService lCAPCreateDataPermissionCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPCreateDataPermission")
    public ApiReturn<LCAPDataPermission> lCAPCreateDataPermission(@RequestBody LCAPCreateDataPermissionCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(body.getDataPermission()));
    } 

}
