package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.validation.ValidationRule; 
import com.defaulttenant.soundbridges.service.logics.LCAPBatchUpdateDeptUserCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPBatchUpdateDeptUserCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPBatchUpdateDeptUserCustomizeController {

    @Autowired
    private LCAPBatchUpdateDeptUserCustomizeService lCAPBatchUpdateDeptUserCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { @ValidationRule(value = "filled",targetName = "body.deptId",argvs = "",errorMsg = "所属部门不得为空")}),@ValidationRuleGroup(value = "/permissionCenter/departmentManagement/2",rules = { @ValidationRule(value = "filled",targetName = "body.deptId",argvs = "",errorMsg = "所属部门不得为空")}),@ValidationRuleGroup(value = "/permissionCenter/departmentManagement/1",rules = { @ValidationRule(value = "filled",targetName = "body.deptId",argvs = "",errorMsg = "所属部门不得为空")})})
    @PostMapping("/api/lcplogics/LCAPBatchUpdateDeptUser")
    public ApiReturn<String> lCAPBatchUpdateDeptUser(@RequestBody LCAPBatchUpdateDeptUserCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPBatchUpdateDeptUserCustomizeService.lCAPBatchUpdateDeptUser(body.getUserIds(), body.getDeptId(), body.getOldDeptId()));
    } 

}
