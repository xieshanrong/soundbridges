package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.javalogic.Sm4decryptCBCService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.Sm4decryptCBCCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class Sm4decryptCBCCustomizeController {

    @Autowired
    private Sm4decryptCBCService sm4decryptCBCService;

    @PostMapping("/api/lcplogics/sm4decryptCBC")
    public ApiReturn<String> sm4decryptCBC(@RequestBody Sm4decryptCBCCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(sm4decryptCBCService.sm4decryptCBC(body.getEncryptedBase64(), body.getKeyHex(), body.getIvHex()));
    } 

}
