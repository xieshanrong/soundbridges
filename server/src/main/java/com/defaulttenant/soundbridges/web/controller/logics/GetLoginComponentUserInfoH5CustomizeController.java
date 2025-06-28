package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.structure.ResultStructure; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.service.logics.GetLoginComponentUserInfoH5CustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetLoginComponentUserInfoH5CustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetLoginComponentUserInfoH5CustomizeController {

    @Autowired
    private GetLoginComponentUserInfoH5CustomizeService getLoginComponentUserInfoH5CustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/loginComponentCallbackPage/0",rules = { })})
    @PostMapping("/api/lcplogics/getLoginComponentUserInfoH5")
    public ApiReturn<ResultStructure> getLoginComponentUserInfoH5(@RequestBody GetLoginComponentUserInfoH5CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getLoginComponentUserInfoH5CustomizeService.getLoginComponentUserInfoH5(body.getSso_token()));
    } 

}
