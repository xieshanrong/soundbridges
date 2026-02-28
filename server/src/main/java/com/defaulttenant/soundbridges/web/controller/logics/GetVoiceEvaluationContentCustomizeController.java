package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetVoiceEvaluationContentCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetVoiceEvaluationContentCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetVoiceEvaluationContentCustomizeController {

    @Autowired
    private GetVoiceEvaluationContentCustomizeService getVoiceEvaluationContentCustomizeService;

    @PostMapping("/api/lcplogics/getVoiceEvaluationContent")
    public ApiReturn<Map<String, Object>> getVoiceEvaluationContent(@RequestBody GetVoiceEvaluationContentCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getVoiceEvaluationContentCustomizeService.getVoiceEvaluationContent(body.getMaterialTypeId(), body.getActivityType()));
    } 

}
