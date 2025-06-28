package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadDataMetaManagementCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.LCAPDataMetaStructureStructure; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadDataMetaManagementCustomizeService; 

@RestController
public class LCAPLoadDataMetaManagementCustomizeController {

    @Autowired
    private LCAPLoadDataMetaManagementCustomizeService lCAPLoadDataMetaManagementCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/1",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/roleManagement/2",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPLoadDataMetaManagement")
    public ApiReturn<List<LCAPDataMetaStructureStructure>> lCAPLoadDataMetaManagement(@RequestBody LCAPLoadDataMetaManagementCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadDataMetaManagementCustomizeService.lCAPLoadDataMetaManagement(body.getDataType(), body.getSearch(), body.getIsLogicAll()));
    } 

}
