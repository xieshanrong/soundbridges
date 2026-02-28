package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.service.logics.VerifyCodeCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.VerifyCodeCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class VerifyCodeCustomizeController {

    @Autowired
    private VerifyCodeCustomizeService verifyCodeCustomizeService;

    @PostMapping("/api/lcplogics/verifyCode")
    public ApiReturn<StandardReturnStructure> verifyCode(@RequestBody VerifyCodeCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(verifyCodeCustomizeService.verifyCode(body.getCode()));
    } 

}
