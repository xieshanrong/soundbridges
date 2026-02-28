package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.UnifiedResponseStructure; 
import com.defaulttenant.soundbridges.service.logics.StartTrainingCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.StartTrainingCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class StartTrainingCustomizeController {

    @Autowired
    private StartTrainingCustomizeService startTrainingCustomizeService;

    @PostMapping("/api/lcplogics/startTraining")
    public ApiReturn<UnifiedResponseStructure> startTraining(@RequestBody StartTrainingCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(startTrainingCustomizeService.startTraining(body.getPh(), body.getTrainModelName(), body.getModelSetId()));
    } 

}
