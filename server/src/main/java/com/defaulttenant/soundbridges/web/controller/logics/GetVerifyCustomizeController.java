package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.disabledPersonsFederation.ApiReturnOfGetVerifyStructure; 
import com.defaulttenant.soundbridges.service.logics.GetVerifyCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetVerifyCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetVerifyCustomizeController {

    @Autowired
    private GetVerifyCustomizeService getVerifyCustomizeService;

    @PostMapping("/api/lcplogics/getVerify")
    public ApiReturn<ApiReturnOfGetVerifyStructure> getVerify(@RequestBody GetVerifyCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getVerifyCustomizeService.getVerify(body.getName(), body.getIdNumber()));
    } 

}
