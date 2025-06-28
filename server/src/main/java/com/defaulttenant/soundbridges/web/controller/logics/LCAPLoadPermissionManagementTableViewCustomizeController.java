package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadPermissionManagementTableViewCustomizeService; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C80044F52C20800A3A9EBD1CF1E9B893; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadPermissionManagementTableViewCustomizeControllerDto; 

@RestController
public class LCAPLoadPermissionManagementTableViewCustomizeController {

    @Autowired
    private LCAPLoadPermissionManagementTableViewCustomizeService lCAPLoadPermissionManagementTableViewCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/permissionManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPLoadPermissionManagementTableView")
    public ApiReturn<AnonymousStructure_C80044F52C20800A3A9EBD1CF1E9B893> lCAPLoadPermissionManagementTableView(@RequestBody LCAPLoadPermissionManagementTableViewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadPermissionManagementTableViewCustomizeService.lCAPLoadPermissionManagementTableView(body.getFilter(), body.getPage(), body.getSize()));
    } 

}
