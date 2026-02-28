package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LogicTryLockWithWaitCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LogicTryLockWithWaitCustomizeController {

    @Autowired
    private LogicTryLockWithWaitCustomizeService logicTryLockWithWaitCustomizeService;

    @PostMapping("/api/lcplogics/logicTryLockWithWait")
    public void logicTryLockWithWait() throws Exception {
        logicTryLockWithWaitCustomizeService.logicTryLockWithWait();
    } 

}
