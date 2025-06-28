package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.structure.ResultStructure; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetLoginComponentUserInfoCustomizeControllerDto; 
import com.defaulttenant.soundbridges.service.logics.GetLoginComponentUserInfoCustomizeService; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetLoginComponentUserInfoCustomizeController {

    @Autowired
    private GetLoginComponentUserInfoCustomizeService getLoginComponentUserInfoCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/secureGatewayCallbackPage/0",rules = { })})
    @PostMapping("/api/lcplogics/getLoginComponentUserInfo")
    public ApiReturn<ResultStructure> getLoginComponentUserInfo(@RequestBody GetLoginComponentUserInfoCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getLoginComponentUserInfoCustomizeService.getLoginComponentUserInfo(body.getSso_token()));
    } 

}
