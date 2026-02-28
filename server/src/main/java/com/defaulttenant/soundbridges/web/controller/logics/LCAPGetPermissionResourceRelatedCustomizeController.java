package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.LCAPPermissionAndResourceStructure; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetPermissionResourceRelatedCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetPermissionResourceRelatedCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetPermissionResourceRelatedCustomizeController {

    @Autowired
    private LCAPGetPermissionResourceRelatedCustomizeService lCAPGetPermissionResourceRelatedCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetPermissionResourceRelated")
    public ApiReturn<List<LCAPPermissionAndResourceStructure>> lCAPGetPermissionResourceRelated(@RequestBody LCAPGetPermissionResourceRelatedCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetPermissionResourceRelatedCustomizeService.lCAPGetPermissionResourceRelated(body.getPermissinId()));
    } 

}
