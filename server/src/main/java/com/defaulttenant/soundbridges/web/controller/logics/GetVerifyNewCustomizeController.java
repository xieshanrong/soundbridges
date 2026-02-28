package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetVerifyNewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetVerifyNewCustomizeControllerDto; 
import com.pernode.verify.api.domain.VerificationResult; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetVerifyNewCustomizeController {

    @Autowired
    private GetVerifyNewCustomizeService getVerifyNewCustomizeService;

    @PostMapping("/api/lcplogics/getVerifyNew")
    public ApiReturn<VerificationResult> getVerifyNew(@RequestBody GetVerifyNewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getVerifyNewCustomizeService.getVerifyNew(body.getName(), body.getIdNumber()));
    } 

}
