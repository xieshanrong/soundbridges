package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.LCAPDataPermission; 
import com.defaulttenant.soundbridges.service.logics.LCAPCreateDataPermissionCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPCreateDataPermissionCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPCreateDataPermissionCustomizeController {

    @Autowired
    private LCAPCreateDataPermissionCustomizeService lCAPCreateDataPermissionCustomizeService;

    @PostMapping("/api/lcplogics/LCAPCreateDataPermission")
    public ApiReturn<LCAPDataPermission> lCAPCreateDataPermission(@RequestBody LCAPCreateDataPermissionCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(body.getDataPermission()));
    } 

}
