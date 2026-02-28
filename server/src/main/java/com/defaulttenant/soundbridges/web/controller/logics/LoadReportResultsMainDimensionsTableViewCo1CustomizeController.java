package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_72EA901A2605EDF881CF53AA4DD7B3D8; 
import com.defaulttenant.soundbridges.service.logics.LoadReportResultsMainDimensionsTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadReportResultsMainDimensionsTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadReportResultsMainDimensionsTableViewCo1CustomizeController {

    @Autowired
    private LoadReportResultsMainDimensionsTableViewCo1CustomizeService loadReportResultsMainDimensionsTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadReportResultsMainDimensionsTableViewCo1")
    public ApiReturn<AnonymousStructure_72EA901A2605EDF881CF53AA4DD7B3D8> loadReportResultsMainDimensionsTableViewCo1(@RequestBody LoadReportResultsMainDimensionsTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadReportResultsMainDimensionsTableViewCo1CustomizeService.loadReportResultsMainDimensionsTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
