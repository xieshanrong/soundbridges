package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPUpdateDepartmentCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPUpdateDepartmentCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPUpdateDepartmentCustomizeController {

    @Autowired
    private LCAPUpdateDepartmentCustomizeService lCAPUpdateDepartmentCustomizeService;

    @PostMapping("/api/lcplogics/LCAPUpdateDepartment")
    public void lCAPUpdateDepartment(@RequestBody LCAPUpdateDepartmentCustomizeControllerDto body) throws Exception {
        lCAPUpdateDepartmentCustomizeService.lCAPUpdateDepartment(body.getDepartment(), body.getOldDeptId(), body.getOldParentDeptId());
    } 

}
