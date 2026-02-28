package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.service.logics.VerifyCodeLatestCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.VerifyCodeLatestCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class VerifyCodeLatestCustomizeController {

    @Autowired
    private VerifyCodeLatestCustomizeService verifyCodeLatestCustomizeService;

    @PostMapping("/api/lcplogics/verifyCodeLatest")
    public ApiReturn<StandardReturnStructure> verifyCodeLatest(@RequestBody VerifyCodeLatestCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(verifyCodeLatestCustomizeService.verifyCodeLatest(body.getCode(), body.getType()));
    } 

}
