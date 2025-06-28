package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.GetUserOverriddenLcap_authCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class Lcap_authGetUserController {

    @Autowired
    private GetUserOverriddenLcap_authCustomizeService getUserOverriddenLcap_authCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/zsjTest/0",rules = { })})
    @PostMapping("/api/lcap_auth/getUser")
    public ApiReturn<LCAPUser> getUser() throws Exception {
        return ApiReturn.of(getUserOverriddenLcap_authCustomizeService.getUserOverriddenLcap_auth());
    } 

}
