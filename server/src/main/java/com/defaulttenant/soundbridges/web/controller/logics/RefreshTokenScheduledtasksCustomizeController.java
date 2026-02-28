package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.RefreshTokenScheduledtasksCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class RefreshTokenScheduledtasksCustomizeController {

    @Autowired
    private RefreshTokenScheduledtasksCustomizeService refreshTokenScheduledtasksCustomizeService;

    @PostMapping("/api/lcplogics/refreshTokenScheduledtasks")
    public void refreshTokenScheduledtasks() throws Exception {
        refreshTokenScheduledtasksCustomizeService.refreshTokenScheduledtasks();
    } 

}
