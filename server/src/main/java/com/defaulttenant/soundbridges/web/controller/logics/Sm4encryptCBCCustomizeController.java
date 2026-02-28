package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.javalogic.Sm4encryptCBCService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.Sm4encryptCBCCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class Sm4encryptCBCCustomizeController {

    @Autowired
    private Sm4encryptCBCService sm4encryptCBCService;

    @PostMapping("/api/lcplogics/sm4encryptCBC")
    public ApiReturn<String> sm4encryptCBC(@RequestBody Sm4encryptCBCCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(sm4encryptCBCService.sm4encryptCBC(body.getData(), body.getKeyHex(), body.getIvHex()));
    } 

}
