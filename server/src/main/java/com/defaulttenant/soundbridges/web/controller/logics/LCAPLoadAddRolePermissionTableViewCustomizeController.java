package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_11D41AC9F109E288F56A994747CB1159; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadAddRolePermissionTableViewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadAddRolePermissionTableViewCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPLoadAddRolePermissionTableViewCustomizeController {

    @Autowired
    private LCAPLoadAddRolePermissionTableViewCustomizeService lCAPLoadAddRolePermissionTableViewCustomizeService;

    @PostMapping("/api/lcplogics/LCAPLoadAddRolePermissionTableView")
    public ApiReturn<AnonymousStructure_11D41AC9F109E288F56A994747CB1159> lCAPLoadAddRolePermissionTableView(@RequestBody LCAPLoadAddRolePermissionTableViewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadAddRolePermissionTableViewCustomizeService.lCAPLoadAddRolePermissionTableView(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getPermissionIdList(), body.getRoleId()));
    } 

}
