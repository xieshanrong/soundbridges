package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.LCAPDepartment; 
import com.defaulttenant.soundbridges.service.logics.LCAPCreateRootDeptCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPCreateRootDeptCustomizeController {

    @Autowired
    private LCAPCreateRootDeptCustomizeService lCAPCreateRootDeptCustomizeService;

    @PostMapping("/api/lcplogics/LCAPCreateRootDept")
    public ApiReturn<LCAPDepartment> lCAPCreateRootDept() throws Exception {
        return ApiReturn.of(lCAPCreateRootDeptCustomizeService.lCAPCreateRootDept());
    } 

}
