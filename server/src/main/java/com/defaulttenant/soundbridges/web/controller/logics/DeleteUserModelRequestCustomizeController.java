package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.ApiReturnOfDeleteUserModelStructure; 
import com.defaulttenant.soundbridges.service.logics.DeleteUserModelRequestCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.DeleteUserModelRequestCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DeleteUserModelRequestCustomizeController {

    @Autowired
    private DeleteUserModelRequestCustomizeService deleteUserModelRequestCustomizeService;

    @PostMapping("/api/lcplogics/deleteUserModelRequest")
    public ApiReturn<ApiReturnOfDeleteUserModelStructure> deleteUserModelRequest(@RequestBody DeleteUserModelRequestCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(deleteUserModelRequestCustomizeService.deleteUserModelRequest(body.getPh(), body.getModelId()));
    } 

}
