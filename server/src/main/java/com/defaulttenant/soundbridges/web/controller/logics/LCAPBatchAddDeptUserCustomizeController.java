package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPBatchAddDeptUserCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.service.logics.LCAPBatchAddDeptUserCustomizeService; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPBatchAddDeptUserCustomizeController {

    @Autowired
    private LCAPBatchAddDeptUserCustomizeService lCAPBatchAddDeptUserCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPBatchAddDeptUser")
    public void lCAPBatchAddDeptUser(@RequestBody LCAPBatchAddDeptUserCustomizeControllerDto body) throws Exception {
        lCAPBatchAddDeptUserCustomizeService.lCAPBatchAddDeptUser(body.getUserIds(), body.getDeptId());
    } 

}
