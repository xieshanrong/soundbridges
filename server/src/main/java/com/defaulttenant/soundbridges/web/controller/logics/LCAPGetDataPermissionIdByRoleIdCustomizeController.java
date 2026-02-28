package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPGetDataPermissionIdByRoleIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetDataPermissionIdByRoleIdCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetDataPermissionIdByRoleIdCustomizeController {

    @Autowired
    private LCAPGetDataPermissionIdByRoleIdCustomizeService lCAPGetDataPermissionIdByRoleIdCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetDataPermissionIdByRoleId")
    public ApiReturn<List<Long>> lCAPGetDataPermissionIdByRoleId(@RequestBody LCAPGetDataPermissionIdByRoleIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetDataPermissionIdByRoleIdCustomizeService.lCAPGetDataPermissionIdByRoleId(body.getRoleId()));
    } 

}
