package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPBatchDeleteDepartmentCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPBatchDeleteDepartmentCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPBatchDeleteDepartmentCustomizeController {

    @Autowired
    private LCAPBatchDeleteDepartmentCustomizeService lCAPBatchDeleteDepartmentCustomizeService;

    @PostMapping("/api/lcplogics/LCAPBatchDeleteDepartment")
    public ApiReturn<String> lCAPBatchDeleteDepartment(@RequestBody LCAPBatchDeleteDepartmentCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPBatchDeleteDepartmentCustomizeService.lCAPBatchDeleteDepartment(body.getIds()));
    } 

}
