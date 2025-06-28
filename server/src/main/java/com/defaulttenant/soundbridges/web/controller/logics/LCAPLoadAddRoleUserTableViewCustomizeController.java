package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_47C167E7217746A55100F50A57F637C0; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadAddRoleUserTableViewCustomizeControllerDto; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadAddRoleUserTableViewCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPLoadAddRoleUserTableViewCustomizeController {

    @Autowired
    private LCAPLoadAddRoleUserTableViewCustomizeService lCAPLoadAddRoleUserTableViewCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPLoadAddRoleUserTableView")
    public ApiReturn<List<AnonymousStructure_47C167E7217746A55100F50A57F637C0>> lCAPLoadAddRoleUserTableView(@RequestBody LCAPLoadAddRoleUserTableViewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadAddRoleUserTableViewCustomizeService.lCAPLoadAddRoleUserTableView(body.getUserIds(), body.getRoleId()));
    } 

}
