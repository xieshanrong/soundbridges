package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.ApiReturnOfFileCompleteStructure; 
import com.defaulttenant.soundbridges.service.logics.NewCloudUploadThirdStageCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.NewCloudUploadThirdStageCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class NewCloudUploadThirdStageCustomizeController {

    @Autowired
    private NewCloudUploadThirdStageCustomizeService newCloudUploadThirdStageCustomizeService;

    @PostMapping("/api/lcplogics/newCloudUploadThirdStage")
    public ApiReturn<ApiReturnOfFileCompleteStructure> newCloudUploadThirdStage(@RequestBody NewCloudUploadThirdStageCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(newCloudUploadThirdStageCustomizeService.newCloudUploadThirdStage(body.getFileId(), body.getUploadId(), body.getContentHash()));
    } 

}
