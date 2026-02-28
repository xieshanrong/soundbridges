package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.VoiceEvaluationStructureStructure; 
import com.defaulttenant.soundbridges.service.logics.VoiceEvaluationCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.VoiceEvaluationCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class VoiceEvaluationCustomizeController {

    @Autowired
    private VoiceEvaluationCustomizeService voiceEvaluationCustomizeService;

    @PostMapping("/api/lcplogics/voiceEvaluation")
    public ApiReturn<VoiceEvaluationStructureStructure> voiceEvaluation(@RequestBody VoiceEvaluationCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(voiceEvaluationCustomizeService.voiceEvaluation(body.getFilename(), body.getContent(), body.getReference_text(), body.getPinyin(), body.getType(), body.getReadRecordId(), body.getMaterialId(), body.getTargetId()));
    } 

}
