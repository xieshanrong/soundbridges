package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.InterfaceDataStructure; 
import com.defaulttenant.soundbridges.service.logics.GetSignatureVerificationCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetSignatureVerificationCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetSignatureVerificationCustomizeController {

    @Autowired
    private GetSignatureVerificationCustomizeService getSignatureVerificationCustomizeService;

    @PostMapping("/api/lcplogics/getSignatureVerification")
    public ApiReturn<InterfaceDataStructure> getSignatureVerification(@RequestBody GetSignatureVerificationCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getSignatureVerificationCustomizeService.getSignatureVerification(body.getSignStr(), body.getTimeStr(), body.getUuid()));
    } 

}
