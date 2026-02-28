package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0254F93EFD7C7224A5F54E0FB3330CC6; 
import com.defaulttenant.soundbridges.service.logics.LoadGeneralModelTrainingTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadGeneralModelTrainingTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadGeneralModelTrainingTableViewCo1CustomizeController {

    @Autowired
    private LoadGeneralModelTrainingTableViewCo1CustomizeService loadGeneralModelTrainingTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadGeneralModelTrainingTableViewCo1")
    public ApiReturn<AnonymousStructure_0254F93EFD7C7224A5F54E0FB3330CC6> loadGeneralModelTrainingTableViewCo1(@RequestBody LoadGeneralModelTrainingTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadGeneralModelTrainingTableViewCo1CustomizeService.loadGeneralModelTrainingTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
