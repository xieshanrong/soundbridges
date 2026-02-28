package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AesEncCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AesEncCustomizeController {

    @Autowired
    private AesEncService aesEncService;

    @PostMapping("/api/lcplogics/aesEnc")
    public ApiReturn<String> aesEnc(@RequestBody AesEncCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(aesEncService.aesEnc(body.getPlainText()));
    } 

}
