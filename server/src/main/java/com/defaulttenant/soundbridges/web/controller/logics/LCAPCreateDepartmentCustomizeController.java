package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.service.logics.LCAPCreateDepartmentCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRule; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPCreateDepartmentCustomizeControllerDto; 

@RestController
public class LCAPCreateDepartmentCustomizeController {

    @Autowired
    private LCAPCreateDepartmentCustomizeService lCAPCreateDepartmentCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { @ValidationRule(value = "filled",targetName = "body.department.name",argvs = "",errorMsg = "部门名称不得为空"),@ValidationRule(value = "maxLength",targetName = "body.department.name",argvs = "{\"max\":50}",errorMsg = ""),@ValidationRule(value = "filled",targetName = "body.department.deptId",argvs = "",errorMsg = "部门标识不得为空"),@ValidationRule(value = "maxLength",targetName = "body.department.deptId",argvs = "{\"max\":50}",errorMsg = "")})})
    @PostMapping("/api/lcplogics/LCAPCreateDepartment")
    public void lCAPCreateDepartment(@RequestBody LCAPCreateDepartmentCustomizeControllerDto body) throws Exception {
        lCAPCreateDepartmentCustomizeService.lCAPCreateDepartment(body.getDepartment());
    } 

}
