package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GeneralModelTrainingCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GeneralModelTrainingCustomizeController {

    @Autowired
    private GeneralModelTrainingCustomizeService generalModelTrainingCustomizeService;

    @PostMapping("/api/lcplogics/generalModelTraining")
    public ApiReturn<String> generalModelTraining() throws Exception {
        return ApiReturn.of(generalModelTrainingCustomizeService.generalModelTraining());
    } 

}
