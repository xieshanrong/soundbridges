package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287; 
import com.defaulttenant.soundbridges.service.logics.GetTextSpeechCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetTextSpeechCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetTextSpeechCustomizeController {

    @Autowired
    private GetTextSpeechCustomizeService getTextSpeechCustomizeService;

    @PostMapping("/api/lcplogics/getTextSpeech")
    public ApiReturn<AnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287> getTextSpeech(@RequestBody GetTextSpeechCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getTextSpeechCustomizeService.getTextSpeech(body.getUuid(), body.getState()));
    } 

}
