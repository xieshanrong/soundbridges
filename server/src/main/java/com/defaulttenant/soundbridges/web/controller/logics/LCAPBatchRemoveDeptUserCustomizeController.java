package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPBatchRemoveDeptUserCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPBatchRemoveDeptUserCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPBatchRemoveDeptUserCustomizeController {

    @Autowired
    private LCAPBatchRemoveDeptUserCustomizeService lCAPBatchRemoveDeptUserCustomizeService;

    @PostMapping("/api/lcplogics/LCAPBatchRemoveDeptUser")
    public ApiReturn<String> lCAPBatchRemoveDeptUser(@RequestBody LCAPBatchRemoveDeptUserCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPBatchRemoveDeptUserCustomizeService.lCAPBatchRemoveDeptUser(body.getUserIds(), body.getDeptId()));
    } 

}
