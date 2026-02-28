package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeController {

    @Autowired
    private LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeService lCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetMappingDeleteByRoleIdAndPermissionId")
    public void lCAPGetMappingDeleteByRoleIdAndPermissionId(@RequestBody LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeControllerDto body) throws Exception {
        lCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeService.lCAPGetMappingDeleteByRoleIdAndPermissionId(body.getRoleId(), body.getPermissionId());
    } 

}
