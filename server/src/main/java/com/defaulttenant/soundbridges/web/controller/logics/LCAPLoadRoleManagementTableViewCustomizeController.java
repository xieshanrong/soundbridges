package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadRoleManagementTableViewCustomizeControllerDto; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadRoleManagementTableViewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_CAC5152BAE2C91DD609E3DFEE343ACC6; 

@RestController
public class LCAPLoadRoleManagementTableViewCustomizeController {

    @Autowired
    private LCAPLoadRoleManagementTableViewCustomizeService lCAPLoadRoleManagementTableViewCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/roleManagement/1",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/roleManagement/2",rules = { })})
    @PostMapping("/api/lcplogics/LCAPLoadRoleManagementTableView")
    public ApiReturn<AnonymousStructure_CAC5152BAE2C91DD609E3DFEE343ACC6> lCAPLoadRoleManagementTableView(@RequestBody LCAPLoadRoleManagementTableViewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadRoleManagementTableViewCustomizeService.lCAPLoadRoleManagementTableView(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
