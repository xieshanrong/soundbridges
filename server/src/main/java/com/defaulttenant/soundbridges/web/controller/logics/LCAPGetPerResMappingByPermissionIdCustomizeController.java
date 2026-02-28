package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B52DC2D77F606C0FB00664C43F486E94; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetPerResMappingByPermissionIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetPerResMappingByPermissionIdCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetPerResMappingByPermissionIdCustomizeController {

    @Autowired
    private LCAPGetPerResMappingByPermissionIdCustomizeService lCAPGetPerResMappingByPermissionIdCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetPerResMappingByPermissionId")
    public ApiReturn<List<AnonymousStructure_B52DC2D77F606C0FB00664C43F486E94>> lCAPGetPerResMappingByPermissionId(@RequestBody LCAPGetPerResMappingByPermissionIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetPerResMappingByPermissionIdCustomizeService.lCAPGetPerResMappingByPermissionId(body.getPermissionId()));
    } 

}
