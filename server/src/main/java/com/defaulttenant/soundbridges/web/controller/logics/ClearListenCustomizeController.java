package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.ClearListenCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class ClearListenCustomizeController {

    @Autowired
    private ClearListenCustomizeService clearListenCustomizeService;

    @PostMapping("/api/lcplogics/clearListen")
    public void clearListen() throws Exception {
        clearListenCustomizeService.clearListen();
    } 

}
