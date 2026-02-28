package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.LCAPDataPermission; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetDataPermissionByResourceNameCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetDataPermissionByResourceNameCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetDataPermissionByResourceNameCustomizeController {

    @Autowired
    private LCAPGetDataPermissionByResourceNameCustomizeService lCAPGetDataPermissionByResourceNameCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetDataPermissionByResourceName")
    public ApiReturn<LCAPDataPermission> lCAPGetDataPermissionByResourceName(@RequestBody LCAPGetDataPermissionByResourceNameCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetDataPermissionByResourceNameCustomizeService.lCAPGetDataPermissionByResourceName(body.getResourceName(), body.getResourceType(), body.getRoleId()));
    } 

}
