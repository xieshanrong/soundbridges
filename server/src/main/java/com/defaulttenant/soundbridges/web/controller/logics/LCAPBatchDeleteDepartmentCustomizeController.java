package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPBatchDeleteDepartmentCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.service.logics.LCAPBatchDeleteDepartmentCustomizeService; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPBatchDeleteDepartmentCustomizeController {

    @Autowired
    private LCAPBatchDeleteDepartmentCustomizeService lCAPBatchDeleteDepartmentCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPBatchDeleteDepartment")
    public ApiReturn<String> lCAPBatchDeleteDepartment(@RequestBody LCAPBatchDeleteDepartmentCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPBatchDeleteDepartmentCustomizeService.lCAPBatchDeleteDepartment(body.getIds()));
    } 

}
