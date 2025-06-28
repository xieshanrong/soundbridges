package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadAddRolePermissionTableViewCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D5C9C5DD94C4E7386BEED9E75D0F06FA; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadAddRolePermissionTableViewCustomizeService; 

@RestController
public class LCAPLoadAddRolePermissionTableViewCustomizeController {

    @Autowired
    private LCAPLoadAddRolePermissionTableViewCustomizeService lCAPLoadAddRolePermissionTableViewCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPLoadAddRolePermissionTableView")
    public ApiReturn<AnonymousStructure_D5C9C5DD94C4E7386BEED9E75D0F06FA> lCAPLoadAddRolePermissionTableView(@RequestBody LCAPLoadAddRolePermissionTableViewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadAddRolePermissionTableViewCustomizeService.lCAPLoadAddRolePermissionTableView(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getPermissionIdList(), body.getRoleId()));
    } 

}
