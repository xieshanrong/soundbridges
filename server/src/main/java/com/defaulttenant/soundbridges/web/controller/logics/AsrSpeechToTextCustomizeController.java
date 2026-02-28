package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.asr.ApiReturnOfSenseVoice2Structure; 
import com.defaulttenant.soundbridges.service.logics.AsrSpeechToTextCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AsrSpeechToTextCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AsrSpeechToTextCustomizeController {

    @Autowired
    private AsrSpeechToTextCustomizeService asrSpeechToTextCustomizeService;

    @PostMapping("/api/lcplogics/asrSpeechToText")
    public ApiReturn<ApiReturnOfSenseVoice2Structure> asrSpeechToText(@RequestBody AsrSpeechToTextCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(asrSpeechToTextCustomizeService.asrSpeechToText(body.getFilename(), body.getContent()));
    } 

}
