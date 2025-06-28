package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetDeptListCustomizeService; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FF3D47421C85AD91C2FDAE6821984202; 

@RestController
public class LCAPGetDeptListCustomizeController {

    @Autowired
    private LCAPGetDeptListCustomizeService lCAPGetDeptListCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/1",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/departmentManagement/2",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/departmentManagement/3",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/departmentManagement/5",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/departmentManagement/4",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetDeptList")
    public ApiReturn<List<AnonymousStructure_FF3D47421C85AD91C2FDAE6821984202>> lCAPGetDeptList() throws Exception {
        return ApiReturn.of(lCAPGetDeptListCustomizeService.lCAPGetDeptList());
    } 

}
