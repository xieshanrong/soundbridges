package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4CE4A75C00CD57D1FFC5E3C3FEA02431; 
import com.defaulttenant.soundbridges.service.logics.LoadActivityStatisticsPageTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadActivityStatisticsPageTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadActivityStatisticsPageTableViewCo1CustomizeController {

    @Autowired
    private LoadActivityStatisticsPageTableViewCo1CustomizeService loadActivityStatisticsPageTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadActivityStatisticsPageTableViewCo1")
    public ApiReturn<AnonymousStructure_4CE4A75C00CD57D1FFC5E3C3FEA02431> loadActivityStatisticsPageTableViewCo1(@RequestBody LoadActivityStatisticsPageTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadActivityStatisticsPageTableViewCo1CustomizeService.loadActivityStatisticsPageTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
