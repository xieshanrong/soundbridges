package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.AsrTextVoiceCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AsrTextVoiceCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AsrTextVoiceCustomizeController {

    @Autowired
    private AsrTextVoiceCustomizeService asrTextVoiceCustomizeService;

    @PostMapping("/api/lcplogics/asrTextVoice")
    public void asrTextVoice(@RequestBody AsrTextVoiceCustomizeControllerDto body) throws Exception {
        asrTextVoiceCustomizeService.asrTextVoice(body.getAsrTextVoiceParam());
    } 

}
