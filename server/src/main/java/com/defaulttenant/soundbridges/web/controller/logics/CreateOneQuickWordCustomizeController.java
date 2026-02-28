package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CreateOneQuickWordCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateOneQuickWordCustomizeController {

    @Autowired
    private CreateOneQuickWordCustomizeService createOneQuickWordCustomizeService;

    @PostMapping("/api/lcplogics/createOneQuickWord")
    public void createOneQuickWord() throws Exception {
        createOneQuickWordCustomizeService.createOneQuickWord();
    } 

}
