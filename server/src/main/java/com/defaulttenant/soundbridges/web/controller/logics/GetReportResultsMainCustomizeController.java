package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.ReportResultsMainListStructure; 
import com.defaulttenant.soundbridges.service.logics.GetReportResultsMainCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetReportResultsMainCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetReportResultsMainCustomizeController {

    @Autowired
    private GetReportResultsMainCustomizeService getReportResultsMainCustomizeService;

    @PostMapping("/api/lcplogics/getReportResultsMain")
    public ApiReturn<ReportResultsMainListStructure> getReportResultsMain(@RequestBody GetReportResultsMainCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getReportResultsMainCustomizeService.getReportResultsMain(body.getReadingMaterialCategoryId()));
    } 

}
