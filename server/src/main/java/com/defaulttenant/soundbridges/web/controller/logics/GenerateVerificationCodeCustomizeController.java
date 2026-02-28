package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.service.logics.GenerateVerificationCodeCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GenerateVerificationCodeCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GenerateVerificationCodeCustomizeController {

    @Autowired
    private GenerateVerificationCodeCustomizeService generateVerificationCodeCustomizeService;

    @PostMapping("/api/lcplogics/generateVerificationCode")
    public ApiReturn<StandardReturnStructure> generateVerificationCode(@RequestBody GenerateVerificationCodeCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(generateVerificationCodeCustomizeService.generateVerificationCode(body.getMaterialConfigId()));
    } 

}
