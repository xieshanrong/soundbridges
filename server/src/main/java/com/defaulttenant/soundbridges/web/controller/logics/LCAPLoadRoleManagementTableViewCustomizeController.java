package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A826EDE8B286A6BFA214E57D236F4588; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadRoleManagementTableViewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadRoleManagementTableViewCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPLoadRoleManagementTableViewCustomizeController {

    @Autowired
    private LCAPLoadRoleManagementTableViewCustomizeService lCAPLoadRoleManagementTableViewCustomizeService;

    @PostMapping("/api/lcplogics/LCAPLoadRoleManagementTableView")
    public ApiReturn<AnonymousStructure_A826EDE8B286A6BFA214E57D236F4588> lCAPLoadRoleManagementTableView(@RequestBody LCAPLoadRoleManagementTableViewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadRoleManagementTableViewCustomizeService.lCAPLoadRoleManagementTableView(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
