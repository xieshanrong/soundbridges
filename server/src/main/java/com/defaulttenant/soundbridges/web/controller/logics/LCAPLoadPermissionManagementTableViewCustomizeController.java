package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A19CC055966714CE3BD426568310EDD2; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadPermissionManagementTableViewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadPermissionManagementTableViewCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPLoadPermissionManagementTableViewCustomizeController {

    @Autowired
    private LCAPLoadPermissionManagementTableViewCustomizeService lCAPLoadPermissionManagementTableViewCustomizeService;

    @PostMapping("/api/lcplogics/LCAPLoadPermissionManagementTableView")
    public ApiReturn<AnonymousStructure_A19CC055966714CE3BD426568310EDD2> lCAPLoadPermissionManagementTableView(@RequestBody LCAPLoadPermissionManagementTableViewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadPermissionManagementTableViewCustomizeService.lCAPLoadPermissionManagementTableView(body.getFilter(), body.getPage(), body.getSize()));
    } 

}
