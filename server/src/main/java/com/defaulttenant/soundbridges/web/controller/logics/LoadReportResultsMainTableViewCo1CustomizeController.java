package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4FB1C550F4EB79CD4253C3FD98EFE309; 
import com.defaulttenant.soundbridges.service.logics.LoadReportResultsMainTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadReportResultsMainTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadReportResultsMainTableViewCo1CustomizeController {

    @Autowired
    private LoadReportResultsMainTableViewCo1CustomizeService loadReportResultsMainTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadReportResultsMainTableViewCo1")
    public ApiReturn<AnonymousStructure_4FB1C550F4EB79CD4253C3FD98EFE309> loadReportResultsMainTableViewCo1(@RequestBody LoadReportResultsMainTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadReportResultsMainTableViewCo1CustomizeService.loadReportResultsMainTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
