package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GenerateEvaluationReportCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GenerateEvaluationReportCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GenerateEvaluationReportCustomizeController {

    @Autowired
    private GenerateEvaluationReportCustomizeService generateEvaluationReportCustomizeService;

    @PostMapping("/api/lcplogics/generateEvaluationReport")
    public ApiReturn<Map<String, String>> generateEvaluationReport(@RequestBody GenerateEvaluationReportCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(generateEvaluationReportCustomizeService.generateEvaluationReport(body.getReadingMaterialCategoryId()));
    } 

}
