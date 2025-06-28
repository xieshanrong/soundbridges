package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AesEncCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.ValidationRule; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class AesEncCustomizeController {

    @Autowired
    private AesEncService aesEncService;

    @Validation(value = { @ValidationRuleGroup(value = "/dashboard/orderOrUnsubscribePage/0",rules = { @ValidationRule(value = "filled",targetName = "body.plainText",argvs = "",errorMsg = "")})})
    @PostMapping("/api/lcplogics/aesEnc")
    public ApiReturn<String> aesEnc(@RequestBody AesEncCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(aesEncService.aesEnc(body.getPlainText()));
    } 

}
