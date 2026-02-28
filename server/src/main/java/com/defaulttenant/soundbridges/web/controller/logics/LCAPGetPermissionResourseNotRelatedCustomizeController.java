package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.LCAPPermissionAndResourceStructure; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetPermissionResourseNotRelatedCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetPermissionResourseNotRelatedCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetPermissionResourseNotRelatedCustomizeController {

    @Autowired
    private LCAPGetPermissionResourseNotRelatedCustomizeService lCAPGetPermissionResourseNotRelatedCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetPermissionResourseNotRelated")
    public ApiReturn<List<LCAPPermissionAndResourceStructure>> lCAPGetPermissionResourseNotRelated(@RequestBody LCAPGetPermissionResourseNotRelatedCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetPermissionResourseNotRelatedCustomizeService.lCAPGetPermissionResourseNotRelated(body.getPermissionId()));
    } 

}
