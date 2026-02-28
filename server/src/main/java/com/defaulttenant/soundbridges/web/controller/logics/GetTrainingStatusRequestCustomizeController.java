package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.ApiReturnOfGetTrainingStatusStructure; 
import com.defaulttenant.soundbridges.service.logics.GetTrainingStatusRequestCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetTrainingStatusRequestCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetTrainingStatusRequestCustomizeController {

    @Autowired
    private GetTrainingStatusRequestCustomizeService getTrainingStatusRequestCustomizeService;

    @PostMapping("/api/lcplogics/getTrainingStatusRequest")
    public ApiReturn<ApiReturnOfGetTrainingStatusStructure> getTrainingStatusRequest(@RequestBody GetTrainingStatusRequestCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getTrainingStatusRequestCustomizeService.getTrainingStatusRequest(body.getPh(), body.getTaskId()));
    } 

}
