package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPBatchAddDeptUserCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPBatchAddDeptUserCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPBatchAddDeptUserCustomizeController {

    @Autowired
    private LCAPBatchAddDeptUserCustomizeService lCAPBatchAddDeptUserCustomizeService;

    @PostMapping("/api/lcplogics/LCAPBatchAddDeptUser")
    public void lCAPBatchAddDeptUser(@RequestBody LCAPBatchAddDeptUserCustomizeControllerDto body) throws Exception {
        lCAPBatchAddDeptUserCustomizeService.lCAPBatchAddDeptUser(body.getUserIds(), body.getDeptId());
    } 

}
