package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.LCAPPermissionAndResourceStructure; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetPermissionResourceRelatedCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetPermissionResourceRelatedCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPGetPermissionResourceRelatedCustomizeController {

    @Autowired
    private LCAPGetPermissionResourceRelatedCustomizeService lCAPGetPermissionResourceRelatedCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/permissionManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetPermissionResourceRelated")
    public ApiReturn<List<LCAPPermissionAndResourceStructure>> lCAPGetPermissionResourceRelated(@RequestBody LCAPGetPermissionResourceRelatedCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetPermissionResourceRelatedCustomizeService.lCAPGetPermissionResourceRelated(body.getPermissinId()));
    } 

}
