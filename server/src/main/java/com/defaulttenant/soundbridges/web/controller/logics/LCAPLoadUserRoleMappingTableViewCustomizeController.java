package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadUserRoleMappingTableViewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A43B95DDE943F37E89AA74CCF8732C90; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadUserRoleMappingTableViewCustomizeControllerDto; 

@RestController
public class LCAPLoadUserRoleMappingTableViewCustomizeController {

    @Autowired
    private LCAPLoadUserRoleMappingTableViewCustomizeService lCAPLoadUserRoleMappingTableViewCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPLoadUserRoleMappingTableView")
    public ApiReturn<AnonymousStructure_A43B95DDE943F37E89AA74CCF8732C90> lCAPLoadUserRoleMappingTableView(@RequestBody LCAPLoadUserRoleMappingTableViewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadUserRoleMappingTableViewCustomizeService.lCAPLoadUserRoleMappingTableView(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
