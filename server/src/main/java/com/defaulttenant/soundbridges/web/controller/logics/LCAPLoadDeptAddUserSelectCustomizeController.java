package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_90BB04F104917B26166C550B4A1B0632; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadDeptAddUserSelectCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadDeptAddUserSelectCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPLoadDeptAddUserSelectCustomizeController {

    @Autowired
    private LCAPLoadDeptAddUserSelectCustomizeService lCAPLoadDeptAddUserSelectCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/departmentManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPLoadDeptAddUserSelect")
    public ApiReturn<AnonymousStructure_90BB04F104917B26166C550B4A1B0632> lCAPLoadDeptAddUserSelect(@RequestBody LCAPLoadDeptAddUserSelectCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadDeptAddUserSelectCustomizeService.lCAPLoadDeptAddUserSelect(body.getPage(), body.getSize(), body.getDeptId(), body.getSearch()));
    } 

}
