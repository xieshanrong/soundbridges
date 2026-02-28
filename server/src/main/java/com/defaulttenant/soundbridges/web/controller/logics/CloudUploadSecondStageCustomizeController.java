package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.ApiReturnOfUploadSecondStageStructure; 
import com.defaulttenant.soundbridges.service.logics.CloudUploadSecondStageCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CloudUploadSecondStageCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CloudUploadSecondStageCustomizeController {

    @Autowired
    private CloudUploadSecondStageCustomizeService cloudUploadSecondStageCustomizeService;

    @PostMapping("/api/lcplogics/cloudUploadSecondStage")
    public ApiReturn<ApiReturnOfUploadSecondStageStructure> cloudUploadSecondStage(@RequestBody CloudUploadSecondStageCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(cloudUploadSecondStageCustomizeService.cloudUploadSecondStage(body.getVo()));
    } 

}
