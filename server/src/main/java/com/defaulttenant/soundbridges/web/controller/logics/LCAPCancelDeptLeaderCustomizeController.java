package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPCancelDeptLeaderCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPCancelDeptLeaderCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPCancelDeptLeaderCustomizeController {

    @Autowired
    private LCAPCancelDeptLeaderCustomizeService lCAPCancelDeptLeaderCustomizeService;

    @PostMapping("/api/lcplogics/LCAPCancelDeptLeader")
    public void lCAPCancelDeptLeader(@RequestBody LCAPCancelDeptLeaderCustomizeControllerDto body) throws Exception {
        lCAPCancelDeptLeaderCustomizeService.lCAPCancelDeptLeader(body.getDeptId(), body.getUserId());
    } 

}
