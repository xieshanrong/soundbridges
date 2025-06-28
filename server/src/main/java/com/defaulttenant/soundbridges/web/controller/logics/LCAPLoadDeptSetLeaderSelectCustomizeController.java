package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadDeptSetLeaderSelectCustomizeControllerDto; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadDeptSetLeaderSelectCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C477D5E68C0A882A877BCEEA4EA2DE1E; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPLoadDeptSetLeaderSelectCustomizeController {

    @Autowired
    private LCAPLoadDeptSetLeaderSelectCustomizeService lCAPLoadDeptSetLeaderSelectCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPLoadDeptSetLeaderSelect")
    public ApiReturn<AnonymousStructure_C477D5E68C0A882A877BCEEA4EA2DE1E> lCAPLoadDeptSetLeaderSelect(@RequestBody LCAPLoadDeptSetLeaderSelectCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadDeptSetLeaderSelectCustomizeService.lCAPLoadDeptSetLeaderSelect(body.getPage(), body.getSize(), body.getDeptId(), body.getFilter()));
    } 

}
