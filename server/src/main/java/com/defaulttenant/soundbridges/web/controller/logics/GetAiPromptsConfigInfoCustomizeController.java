package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.entities.AiPromptsConfigEntity; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.service.logics.GetAiPromptsConfigInfoCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetAiPromptsConfigInfoCustomizeController {

    @Autowired
    private GetAiPromptsConfigInfoCustomizeService getAiPromptsConfigInfoCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/practiceAI/0",rules = { }),@ValidationRuleGroup(value = "/zsjTest/0",rules = { })})
    @PostMapping("/api/lcplogics/getAiPromptsConfigInfo")
    public ApiReturn<AiPromptsConfigEntity> getAiPromptsConfigInfo() throws Exception {
        return ApiReturn.of(getAiPromptsConfigInfoCustomizeService.getAiPromptsConfigInfo());
    } 

}
