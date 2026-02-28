package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.ReportResultsMainObjStructure; 
import com.defaulttenant.soundbridges.service.logics.GetEvaluationReportCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetEvaluationReportCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetEvaluationReportCustomizeController {

    @Autowired
    private GetEvaluationReportCustomizeService getEvaluationReportCustomizeService;

    @PostMapping("/api/lcplogics/getEvaluationReport")
    public ApiReturn<ReportResultsMainObjStructure> getEvaluationReport(@RequestBody GetEvaluationReportCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getEvaluationReportCustomizeService.getEvaluationReport(body.getReadingMaterialCategoryId()));
    } 

}
