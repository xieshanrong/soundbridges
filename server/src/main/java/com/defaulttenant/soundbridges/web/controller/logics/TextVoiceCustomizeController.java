package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.TextVoiceCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.TextVoiceCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class TextVoiceCustomizeController {

    @Autowired
    private TextVoiceCustomizeService textVoiceCustomizeService;

    @PostMapping("/api/lcplogics/textVoice")
    public ApiReturn<String> textVoice(@RequestBody TextVoiceCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(textVoiceCustomizeService.textVoice(body.getText()));
    } 

}
