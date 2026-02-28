package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.asr.ApiReturnOfSenseVoice2Structure; 
import com.defaulttenant.soundbridges.service.logics.AsrSpeechToTextForAiCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AsrSpeechToTextForAiCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AsrSpeechToTextForAiCustomizeController {

    @Autowired
    private AsrSpeechToTextForAiCustomizeService asrSpeechToTextForAiCustomizeService;

    @PostMapping("/api/lcplogics/asrSpeechToTextForAi")
    public ApiReturn<ApiReturnOfSenseVoice2Structure> asrSpeechToTextForAi(@RequestBody AsrSpeechToTextForAiCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(asrSpeechToTextForAiCustomizeService.asrSpeechToTextForAi(body.getFilename(), body.getContent()));
    } 

}
