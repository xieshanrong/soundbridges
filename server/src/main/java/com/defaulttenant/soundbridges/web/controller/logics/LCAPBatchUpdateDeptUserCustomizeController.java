package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPBatchUpdateDeptUserCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPBatchUpdateDeptUserCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPBatchUpdateDeptUserCustomizeController {

    @Autowired
    private LCAPBatchUpdateDeptUserCustomizeService lCAPBatchUpdateDeptUserCustomizeService;

    @PostMapping("/api/lcplogics/LCAPBatchUpdateDeptUser")
    public ApiReturn<String> lCAPBatchUpdateDeptUser(@RequestBody LCAPBatchUpdateDeptUserCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPBatchUpdateDeptUserCustomizeService.lCAPBatchUpdateDeptUser(body.getUserIds(), body.getDeptId(), body.getOldDeptId()));
    } 

}
