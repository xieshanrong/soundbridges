package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.WxLoginParamStructure; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.service.logics.TouristLoginCustomizeService; 

@RestController
public class TouristLoginCustomizeController {

    @Autowired
    private TouristLoginCustomizeService touristLoginCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/accountDel/0",rules = { }),@ValidationRuleGroup(value = "/zsjTest/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/personCenter/2",rules = { }),@ValidationRuleGroup(value = "/m/index/0",rules = { }),@ValidationRuleGroup(value = "/m/login/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/personCenter/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/personCenter/1",rules = { })})
    @PostMapping("/api/lcplogics/touristLogin")
    public ApiReturn<WxLoginParamStructure> touristLogin() throws Exception {
        return ApiReturn.of(touristLoginCustomizeService.touristLogin());
    } 

}
