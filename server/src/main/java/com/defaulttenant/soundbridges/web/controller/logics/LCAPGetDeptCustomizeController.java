package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetDeptCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDepartment; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetDeptCustomizeService; 

@RestController
public class LCAPGetDeptCustomizeController {

    @Autowired
    private LCAPGetDeptCustomizeService lCAPGetDeptCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/2",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/departmentManagement/1",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetDept")
    public ApiReturn<LCAPDepartment> lCAPGetDept(@RequestBody LCAPGetDeptCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetDeptCustomizeService.lCAPGetDept(body.getDeptId()));
    } 

}
