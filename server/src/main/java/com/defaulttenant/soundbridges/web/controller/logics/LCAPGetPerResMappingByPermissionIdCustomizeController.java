package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetPerResMappingByPermissionIdCustomizeControllerDto; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D99966CE0A06FAAEEADD3A36C43F7DFF; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetPerResMappingByPermissionIdCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPGetPerResMappingByPermissionIdCustomizeController {

    @Autowired
    private LCAPGetPerResMappingByPermissionIdCustomizeService lCAPGetPerResMappingByPermissionIdCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/permissionManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetPerResMappingByPermissionId")
    public ApiReturn<List<AnonymousStructure_D99966CE0A06FAAEEADD3A36C43F7DFF>> lCAPGetPerResMappingByPermissionId(@RequestBody LCAPGetPerResMappingByPermissionIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetPerResMappingByPermissionIdCustomizeService.lCAPGetPerResMappingByPermissionId(body.getPermissionId()));
    } 

}
