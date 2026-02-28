package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.service.logics.NewGenerateCateAndContentCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class NewGenerateCateAndContentCustomizeController {

    @Autowired
    private NewGenerateCateAndContentCustomizeService newGenerateCateAndContentCustomizeService;

    @PostMapping("/api/lcplogics/newGenerateCateAndContent")
    public ApiReturn<StandardReturnStructure> newGenerateCateAndContent() throws Exception {
        return ApiReturn.of(newGenerateCateAndContentCustomizeService.newGenerateCateAndContent());
    } 

}
