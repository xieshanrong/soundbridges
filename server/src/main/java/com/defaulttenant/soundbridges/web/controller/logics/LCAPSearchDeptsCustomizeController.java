package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPSearchDeptsCustomizeControllerDto; 
import com.defaulttenant.soundbridges.service.logics.LCAPSearchDeptsCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0897AFAA83AFC224C278930E426A5B0C; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPSearchDeptsCustomizeController {

    @Autowired
    private LCAPSearchDeptsCustomizeService lCAPSearchDeptsCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/departmentManagement/2",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/departmentManagement/1",rules = { })})
    @PostMapping("/api/lcplogics/LCAPSearchDepts")
    public ApiReturn<AnonymousStructure_0897AFAA83AFC224C278930E426A5B0C> lCAPSearchDepts(@RequestBody LCAPSearchDeptsCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPSearchDeptsCustomizeService.lCAPSearchDepts(body.getName()));
    } 

}
