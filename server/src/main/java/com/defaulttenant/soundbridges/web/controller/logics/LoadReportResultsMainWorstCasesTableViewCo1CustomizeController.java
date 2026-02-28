package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5BD6634EDDB5DFC0437F1973E75C42C6; 
import com.defaulttenant.soundbridges.service.logics.LoadReportResultsMainWorstCasesTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadReportResultsMainWorstCasesTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadReportResultsMainWorstCasesTableViewCo1CustomizeController {

    @Autowired
    private LoadReportResultsMainWorstCasesTableViewCo1CustomizeService loadReportResultsMainWorstCasesTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadReportResultsMainWorstCasesTableViewCo1")
    public ApiReturn<AnonymousStructure_5BD6634EDDB5DFC0437F1973E75C42C6> loadReportResultsMainWorstCasesTableViewCo1(@RequestBody LoadReportResultsMainWorstCasesTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadReportResultsMainWorstCasesTableViewCo1CustomizeService.loadReportResultsMainWorstCasesTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
