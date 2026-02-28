package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPCreateIdeRoleDataPermissionCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPCreateIdeRoleDataPermissionCustomizeController {

    @Autowired
    private LCAPCreateIdeRoleDataPermissionCustomizeService lCAPCreateIdeRoleDataPermissionCustomizeService;

    @PostMapping("/api/lcplogics/LCAPCreateIdeRoleDataPermission")
    public ApiReturn<Long> lCAPCreateIdeRoleDataPermission() throws Exception {
        return ApiReturn.of(lCAPCreateIdeRoleDataPermissionCustomizeService.lCAPCreateIdeRoleDataPermission());
    } 

}
