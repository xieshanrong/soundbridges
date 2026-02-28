package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.service.logics.GenerateCateAndContentCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GenerateCateAndContentCustomizeController {

    @Autowired
    private GenerateCateAndContentCustomizeService generateCateAndContentCustomizeService;

    @PostMapping("/api/lcplogics/generateCateAndContent")
    public ApiReturn<StandardReturnStructure> generateCateAndContent() throws Exception {
        return ApiReturn.of(generateCateAndContentCustomizeService.generateCateAndContent());
    } 

}
