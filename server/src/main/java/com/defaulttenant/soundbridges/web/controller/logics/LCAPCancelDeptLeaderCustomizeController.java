package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPCancelDeptLeaderCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.service.logics.LCAPCancelDeptLeaderCustomizeService; 

@RestController
public class LCAPCancelDeptLeaderCustomizeController {

    @Autowired
    private LCAPCancelDeptLeaderCustomizeService lCAPCancelDeptLeaderCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPCancelDeptLeader")
    public void lCAPCancelDeptLeader(@RequestBody LCAPCancelDeptLeaderCustomizeControllerDto body) throws Exception {
        lCAPCancelDeptLeaderCustomizeService.lCAPCancelDeptLeader(body.getDeptId(), body.getUserId());
    } 

}
