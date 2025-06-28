package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.service.logics.DelUserInfoCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class DelUserInfoCustomizeController {

    @Autowired
    private DelUserInfoCustomizeService delUserInfoCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/accountDel/0",rules = { })})
    @PostMapping("/api/lcplogics/delUserInfo")
    public void delUserInfo() throws Exception {
        delUserInfoCustomizeService.delUserInfo();
    } 

}
