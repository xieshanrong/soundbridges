package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPSetDeptLeaderCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPSetDeptLeaderCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPSetDeptLeaderCustomizeController {

    @Autowired
    private LCAPSetDeptLeaderCustomizeService lCAPSetDeptLeaderCustomizeService;

    @PostMapping("/api/lcplogics/LCAPSetDeptLeader")
    public void lCAPSetDeptLeader(@RequestBody LCAPSetDeptLeaderCustomizeControllerDto body) throws Exception {
        lCAPSetDeptLeaderCustomizeService.lCAPSetDeptLeader(body.getDeptId(), body.getUserId());
    } 

}
