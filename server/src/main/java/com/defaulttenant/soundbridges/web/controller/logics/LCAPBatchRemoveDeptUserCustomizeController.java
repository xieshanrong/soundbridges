package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPBatchRemoveDeptUserCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.service.logics.LCAPBatchRemoveDeptUserCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPBatchRemoveDeptUserCustomizeController {

    @Autowired
    private LCAPBatchRemoveDeptUserCustomizeService lCAPBatchRemoveDeptUserCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/departmentManagement/1",rules = { })})
    @PostMapping("/api/lcplogics/LCAPBatchRemoveDeptUser")
    public ApiReturn<String> lCAPBatchRemoveDeptUser(@RequestBody LCAPBatchRemoveDeptUserCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPBatchRemoveDeptUserCustomizeService.lCAPBatchRemoveDeptUser(body.getUserIds(), body.getDeptId()));
    } 

}
