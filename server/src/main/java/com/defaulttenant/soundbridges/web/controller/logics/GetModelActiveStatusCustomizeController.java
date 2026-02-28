package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.ApiReturnOfGetModelActiveStatusStructure; 
import com.defaulttenant.soundbridges.service.logics.GetModelActiveStatusCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetModelActiveStatusCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetModelActiveStatusCustomizeController {

    @Autowired
    private GetModelActiveStatusCustomizeService getModelActiveStatusCustomizeService;

    @PostMapping("/api/lcplogics/getModelActiveStatus")
    public ApiReturn<ApiReturnOfGetModelActiveStatusStructure> getModelActiveStatus(@RequestBody GetModelActiveStatusCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getModelActiveStatusCustomizeService.getModelActiveStatus(body.getModelId()));
    } 

}
