package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.ResultExplanaAiCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.ResultExplanaAiCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class ResultExplanaAiCustomizeController {

    @Autowired
    private ResultExplanaAiCustomizeService resultExplanaAiCustomizeService;

    @PostMapping("/api/lcplogics/resultExplanaAi")
    public ApiReturn<Map<String, String>> resultExplanaAi(@RequestBody ResultExplanaAiCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(resultExplanaAiCustomizeService.resultExplanaAi(body.getType(), body.getVoiceEvaluationDetailedId(), body.getReportResultsMainWorstCasesId()));
    } 

}
