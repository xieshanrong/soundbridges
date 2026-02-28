package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.ReportResultsMainObjStructure; 
import com.defaulttenant.soundbridges.service.logics.GetReportResultsMainDetailsCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetReportResultsMainDetailsCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetReportResultsMainDetailsCustomizeController {

    @Autowired
    private GetReportResultsMainDetailsCustomizeService getReportResultsMainDetailsCustomizeService;

    @PostMapping("/api/lcplogics/getReportResultsMainDetails")
    public ApiReturn<ReportResultsMainObjStructure> getReportResultsMainDetails(@RequestBody GetReportResultsMainDetailsCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getReportResultsMainDetailsCustomizeService.getReportResultsMainDetails(body.getReportResultsMainId()));
    } 

}
