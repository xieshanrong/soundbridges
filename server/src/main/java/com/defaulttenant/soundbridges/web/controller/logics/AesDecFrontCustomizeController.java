package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.javalogic.AesDecFrontService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AesDecFrontCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AesDecFrontCustomizeController {

    @Autowired
    private AesDecFrontService aesDecFrontService;

    @PostMapping("/api/lcplogics/aesDecFront")
    public ApiReturn<String> aesDecFront(@RequestBody AesDecFrontCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(aesDecFrontService.aesDecFront(body.getEncryptedData()));
    } 

}
