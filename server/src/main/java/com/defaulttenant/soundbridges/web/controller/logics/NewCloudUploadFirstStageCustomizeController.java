package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.ApiReturnOfFileCreateStructure; 
import com.defaulttenant.soundbridges.service.logics.NewCloudUploadFirstStageCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.NewCloudUploadFirstStageCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class NewCloudUploadFirstStageCustomizeController {

    @Autowired
    private NewCloudUploadFirstStageCustomizeService newCloudUploadFirstStageCustomizeService;

    @PostMapping("/api/lcplogics/newCloudUploadFirstStage")
    public ApiReturn<ApiReturnOfFileCreateStructure> newCloudUploadFirstStage(@RequestBody NewCloudUploadFirstStageCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(newCloudUploadFirstStageCustomizeService.newCloudUploadFirstStage(body.getContentName(), body.getContentSize(), body.getContentDesc()));
    } 

}
