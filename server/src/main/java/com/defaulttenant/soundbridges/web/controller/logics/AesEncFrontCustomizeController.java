package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.javalogic.AesEncFrontRervice; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AesEncFrontCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AesEncFrontCustomizeController {

    @Autowired
    private AesEncFrontRervice aesEncFrontRervice;

    @PostMapping("/api/lcplogics/aesEncFront")
    public ApiReturn<String> aesEncFront(@RequestBody AesEncFrontCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(aesEncFrontRervice.aesEncFront(body.getPlainText()));
    } 

}
