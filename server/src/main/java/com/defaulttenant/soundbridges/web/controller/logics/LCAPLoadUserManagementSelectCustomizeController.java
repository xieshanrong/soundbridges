package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_90BB04F104917B26166C550B4A1B0632; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadUserManagementSelectCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadUserManagementSelectCustomizeControllerDto; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPLoadUserManagementSelectCustomizeController {

    @Autowired
    private LCAPLoadUserManagementSelectCustomizeService lCAPLoadUserManagementSelectCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/userManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPLoadUserManagementSelect")
    public ApiReturn<AnonymousStructure_90BB04F104917B26166C550B4A1B0632> lCAPLoadUserManagementSelect(@RequestBody LCAPLoadUserManagementSelectCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadUserManagementSelectCustomizeService.lCAPLoadUserManagementSelect(body.getPage(), body.getSize(), body.getUserId(), body.getName()));
    } 

}
