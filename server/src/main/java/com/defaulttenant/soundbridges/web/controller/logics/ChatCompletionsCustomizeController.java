package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.google.common.collect.Lists; 
import com.netease.codewave.nasl.java.definition.error.InterfaceError; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.ChatCompletionsCustomizeControllerDto; 
import com.defaulttenant.soundbridges.service.logics.ChatCompletionsCustomizeService; 

@RestController
public class ChatCompletionsCustomizeController {

    @Autowired
    private ChatCompletionsCustomizeService chatCompletionsCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/jktest/0",rules = { })})
    @PostMapping("/api/lcplogics/chatCompletions")
    public ApiReturn<Object> chatCompletions(@RequestBody ChatCompletionsCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(LogicCallUtils.callWithError(() -> chatCompletionsCustomizeService.chatCompletions(body.getContent(), body.getAudioRspUrl()), false, "", Lists.newArrayList(InterfaceError.class)));
    } 

}
