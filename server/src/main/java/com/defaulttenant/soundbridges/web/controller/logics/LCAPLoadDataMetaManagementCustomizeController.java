package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.LCAPDataMetaStructureStructure; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadDataMetaManagementCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadDataMetaManagementCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPLoadDataMetaManagementCustomizeController {

    @Autowired
    private LCAPLoadDataMetaManagementCustomizeService lCAPLoadDataMetaManagementCustomizeService;

    @PostMapping("/api/lcplogics/LCAPLoadDataMetaManagement")
    public ApiReturn<List<LCAPDataMetaStructureStructure>> lCAPLoadDataMetaManagement(@RequestBody LCAPLoadDataMetaManagementCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadDataMetaManagementCustomizeService.lCAPLoadDataMetaManagement(body.getDataType(), body.getSearch(), body.getIsLogicAll()));
    } 

}
