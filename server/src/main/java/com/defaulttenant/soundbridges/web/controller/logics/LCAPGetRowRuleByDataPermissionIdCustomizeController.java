package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRowRuleItem; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetRowRuleByDataPermissionIdCustomizeService; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetRowRuleByDataPermissionIdCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPGetRowRuleByDataPermissionIdCustomizeController {

    @Autowired
    private LCAPGetRowRuleByDataPermissionIdCustomizeService lCAPGetRowRuleByDataPermissionIdCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetRowRuleByDataPermissionId")
    public ApiReturn<List<LCAPRowRuleItem>> lCAPGetRowRuleByDataPermissionId(@RequestBody LCAPGetRowRuleByDataPermissionIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetRowRuleByDataPermissionIdCustomizeService.lCAPGetRowRuleByDataPermissionId(body.getDataPermissionId()));
    } 

}
