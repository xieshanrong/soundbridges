package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.service.logics.RemoveTokenOverriddenLcap_authCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class Lcap_authRemoveTokenController {

    @Autowired
    private RemoveTokenOverriddenLcap_authCustomizeService removeTokenOverriddenLcap_authCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/user/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/personCenter/0",rules = { })})
    @PostMapping("/api/lcap_auth/removeToken")
    public ApiReturn<Boolean> removeToken() throws Exception {
        return ApiReturn.of(removeTokenOverriddenLcap_authCustomizeService.removeTokenOverriddenLcap_auth());
    } 

}
