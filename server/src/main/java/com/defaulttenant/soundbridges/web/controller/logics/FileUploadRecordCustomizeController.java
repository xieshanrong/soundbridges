package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.FileUploadRecordCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.FileUploadRecordCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class FileUploadRecordCustomizeController {

    @Autowired
    private FileUploadRecordCustomizeService fileUploadRecordCustomizeService;

    @PostMapping("/api/lcplogics/fileUploadRecord")
    public void fileUploadRecord(@RequestBody FileUploadRecordCustomizeControllerDto body) throws Exception {
        fileUploadRecordCustomizeService.fileUploadRecord(body.getFileUrl(), body.getFileContent());
    } 

}
