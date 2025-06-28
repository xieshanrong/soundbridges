package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDepartment; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.service.logics.LCAPCreateRootDeptCustomizeService; 

@RestController
public class LCAPCreateRootDeptCustomizeController {

    @Autowired
    private LCAPCreateRootDeptCustomizeService lCAPCreateRootDeptCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPCreateRootDept")
    public ApiReturn<LCAPDepartment> lCAPCreateRootDept() throws Exception {
        return ApiReturn.of(lCAPCreateRootDeptCustomizeService.lCAPCreateRootDept());
    } 

}
