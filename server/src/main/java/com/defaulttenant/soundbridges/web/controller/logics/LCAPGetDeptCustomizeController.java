package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.LCAPDepartment; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetDeptCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetDeptCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetDeptCustomizeController {

    @Autowired
    private LCAPGetDeptCustomizeService lCAPGetDeptCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetDept")
    public ApiReturn<LCAPDepartment> lCAPGetDept(@RequestBody LCAPGetDeptCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetDeptCustomizeService.lCAPGetDept(body.getDeptId()));
    } 

}
