package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C477D5E68C0A882A877BCEEA4EA2DE1E; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPSearchDeptUsersCustomizeControllerDto; 
import com.defaulttenant.soundbridges.service.logics.LCAPSearchDeptUsersCustomizeService; 

@RestController
public class LCAPSearchDeptUsersCustomizeController {

    @Autowired
    private LCAPSearchDeptUsersCustomizeService lCAPSearchDeptUsersCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPSearchDeptUsers")
    public ApiReturn<AnonymousStructure_C477D5E68C0A882A877BCEEA4EA2DE1E> lCAPSearchDeptUsers(@RequestBody LCAPSearchDeptUsersCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPSearchDeptUsersCustomizeService.lCAPSearchDeptUsers(body.getName()));
    } 

}
