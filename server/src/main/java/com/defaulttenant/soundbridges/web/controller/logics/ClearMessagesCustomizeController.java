package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.ClearMessagesCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class ClearMessagesCustomizeController {

    @Autowired
    private ClearMessagesCustomizeService clearMessagesCustomizeService;

    @PostMapping("/api/lcplogics/clearMessages")
    public void clearMessages() throws Exception {
        clearMessagesCustomizeService.clearMessages();
    } 

}
