package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.TextVoiceBodyStructure; 
import com.defaulttenant.soundbridges.service.logics.TextVoiceCallbackCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class TextVoiceBackController {

    @Autowired
    private TextVoiceCallbackCustomizeService textVoiceCallbackCustomizeService;

    @PostMapping("/rest/textVoiceBack")
    public void textVoiceBack(@RequestBody TextVoiceBodyStructure body) throws Exception {
        textVoiceCallbackCustomizeService.textVoiceCallback(body);
    } 

}
