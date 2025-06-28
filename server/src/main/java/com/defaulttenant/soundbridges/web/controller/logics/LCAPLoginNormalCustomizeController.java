package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.validation.ValidationRule; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoginNormalCustomizeService; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoginNormalCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.domain.structure.LCAPLoginResponseStructure; 

@RestController
public class LCAPLoginNormalCustomizeController {

    @Autowired
    private LCAPLoginNormalCustomizeService lCAPLoginNormalCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/login/0",rules = { @ValidationRule(value = "filled",targetName = "body.userName",argvs = "",errorMsg = "账号不得为空"),@ValidationRule(value = "filled",targetName = "body.passWord",argvs = "",errorMsg = "密码不得为空")})})
    @PostMapping("/api/lcplogics/LCAPLoginNormal")
    public ApiReturn<LCAPLoginResponseStructure> lCAPLoginNormal(@RequestBody LCAPLoginNormalCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoginNormalCustomizeService.lCAPLoginNormal(body.getUserName(), body.getPassWord()));
    } 

}
