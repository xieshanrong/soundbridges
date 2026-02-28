package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.ApiReturnOfPcUploadFileRequestStructure; 
import com.defaulttenant.soundbridges.service.logics.CloudUploadFirstStageCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CloudUploadFirstStageCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CloudUploadFirstStageCustomizeController {

    @Autowired
    private CloudUploadFirstStageCustomizeService cloudUploadFirstStageCustomizeService;

    @PostMapping("/api/lcplogics/cloudUploadFirstStage")
    public ApiReturn<ApiReturnOfPcUploadFileRequestStructure> cloudUploadFirstStage(@RequestBody CloudUploadFirstStageCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(cloudUploadFirstStageCustomizeService.cloudUploadFirstStage(body.getContentName(), body.getContentSize(), body.getContentDesc()));
    } 

}
