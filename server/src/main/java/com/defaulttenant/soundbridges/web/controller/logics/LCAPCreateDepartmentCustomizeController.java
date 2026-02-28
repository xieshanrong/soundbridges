package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPCreateDepartmentCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPCreateDepartmentCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPCreateDepartmentCustomizeController {

    @Autowired
    private LCAPCreateDepartmentCustomizeService lCAPCreateDepartmentCustomizeService;

    @PostMapping("/api/lcplogics/LCAPCreateDepartment")
    public void lCAPCreateDepartment(@RequestBody LCAPCreateDepartmentCustomizeControllerDto body) throws Exception {
        lCAPCreateDepartmentCustomizeService.lCAPCreateDepartment(body.getDepartment());
    } 

}
