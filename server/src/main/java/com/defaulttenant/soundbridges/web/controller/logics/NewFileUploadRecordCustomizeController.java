package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.NewFileUploadRecordCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.NewFileUploadRecordCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class NewFileUploadRecordCustomizeController {

    @Autowired
    private NewFileUploadRecordCustomizeService newFileUploadRecordCustomizeService;

    @PostMapping("/api/lcplogics/newFileUploadRecord")
    public ApiReturn<Map<String, Object>> newFileUploadRecord(@RequestBody NewFileUploadRecordCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(newFileUploadRecordCustomizeService.newFileUploadRecord(body.getFileContent(), body.getContentId(), body.getFileSize(), body.getFileDuration()));
    } 

}
