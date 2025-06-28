package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetAiConversationsCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.service.logics.GetAiConversationsCustomizeService; 

@RestController
public class GetAiConversationsCustomizeController {

    @Autowired
    private GetAiConversationsCustomizeService getAiConversationsCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/zsjTest/0",rules = { }),@ValidationRuleGroup(value = "/zsjTest/1",rules = { })})
    @PostMapping("/api/lcplogics/getAiConversations")
    public ApiReturn<String> getAiConversations(@RequestBody GetAiConversationsCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getAiConversationsCustomizeService.getAiConversations(body.getQuestion()));
    } 

}
