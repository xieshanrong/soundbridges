package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.LCAPPermissionAndResourceStructure; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetPermissionResourseNotRelatedCustomizeControllerDto; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetPermissionResourseNotRelatedCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPGetPermissionResourseNotRelatedCustomizeController {

    @Autowired
    private LCAPGetPermissionResourseNotRelatedCustomizeService lCAPGetPermissionResourseNotRelatedCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/permissionManagement/1",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/permissionManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetPermissionResourseNotRelated")
    public ApiReturn<List<LCAPPermissionAndResourceStructure>> lCAPGetPermissionResourseNotRelated(@RequestBody LCAPGetPermissionResourseNotRelatedCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetPermissionResourseNotRelatedCustomizeService.lCAPGetPermissionResourseNotRelated(body.getPermissionId()));
    } 

}
