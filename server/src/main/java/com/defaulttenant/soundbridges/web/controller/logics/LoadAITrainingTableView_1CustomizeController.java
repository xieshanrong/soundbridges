package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5ED971AD08AC4731B9915137F8CA5999; 
import com.defaulttenant.soundbridges.service.logics.LoadAITrainingTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadAITrainingTableView_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadAITrainingTableView_1CustomizeController {

    @Autowired
    private LoadAITrainingTableView_1CustomizeService loadAITrainingTableView_1CustomizeService;

    @PostMapping("/api/lcplogics/loadAITrainingTableView_1")
    public ApiReturn<AnonymousStructure_5ED971AD08AC4731B9915137F8CA5999> loadAITrainingTableView_1(@RequestBody LoadAITrainingTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadAITrainingTableView_1CustomizeService.loadAITrainingTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
