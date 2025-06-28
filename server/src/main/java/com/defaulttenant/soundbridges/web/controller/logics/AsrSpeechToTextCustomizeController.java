package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.AsrSpeechToTextCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AsrSpeechToTextCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.apis.asr.ApiReturnOfAsrStructure; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class AsrSpeechToTextCustomizeController {

    @Autowired
    private AsrSpeechToTextCustomizeService asrSpeechToTextCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/faceToFace/0",rules = { }),@ValidationRuleGroup(value = "/m/index/practiceAI/0",rules = { })})
    @PostMapping("/api/lcplogics/asrSpeechToText")
    public ApiReturn<ApiReturnOfAsrStructure> asrSpeechToText(@RequestBody AsrSpeechToTextCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(asrSpeechToTextCustomizeService.asrSpeechToText(body.getFilename(), body.getContent()));
    } 

}
