package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AesDecCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AesDecCustomizeController {

    @Autowired
    private AesDecService aesDecService;

    @PostMapping("/api/lcplogics/aesDec")
    public ApiReturn<String> aesDec(@RequestBody AesDecCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(aesDecService.aesDec(body.getEncryptedData()));
    } 

}
