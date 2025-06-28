package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPSetDeptLeaderCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.service.logics.LCAPSetDeptLeaderCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRule; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPSetDeptLeaderCustomizeController {

    @Autowired
    private LCAPSetDeptLeaderCustomizeService lCAPSetDeptLeaderCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/1",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { @ValidationRule(value = "filled",targetName = "body.userId",argvs = "",errorMsg = "部门主管不能为空")})})
    @PostMapping("/api/lcplogics/LCAPSetDeptLeader")
    public void lCAPSetDeptLeader(@RequestBody LCAPSetDeptLeaderCustomizeControllerDto body) throws Exception {
        lCAPSetDeptLeaderCustomizeService.lCAPSetDeptLeader(body.getDeptId(), body.getUserId());
    } 

}
