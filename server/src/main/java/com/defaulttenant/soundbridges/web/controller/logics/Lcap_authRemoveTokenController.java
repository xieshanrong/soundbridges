package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.RemoveTokenOverriddenLcap_authCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class Lcap_authRemoveTokenController {

    @Autowired
    private RemoveTokenOverriddenLcap_authCustomizeService removeTokenOverriddenLcap_authCustomizeService;

    @PostMapping("/api/lcap_auth/removeToken")
    public ApiReturn<Boolean> removeToken() throws Exception {
        return ApiReturn.of(removeTokenOverriddenLcap_authCustomizeService.removeTokenOverriddenLcap_auth());
    } 

}
