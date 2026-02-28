package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_62AC5658D9060A2ECEDFC1CA35DF16A2; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetPermissionByRoleIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetPermissionByRoleIdCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetPermissionByRoleIdCustomizeController {

    @Autowired
    private LCAPGetPermissionByRoleIdCustomizeService lCAPGetPermissionByRoleIdCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetPermissionByRoleId")
    public ApiReturn<AnonymousStructure_62AC5658D9060A2ECEDFC1CA35DF16A2> lCAPGetPermissionByRoleId(@RequestBody LCAPGetPermissionByRoleIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetPermissionByRoleIdCustomizeService.lCAPGetPermissionByRoleId(body.getRoleId(), body.getPage(), body.getSize()));
    } 

}
