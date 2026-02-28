package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.FileUploadRecordRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.FileUploadRecordVoStructure; 
import com.defaulttenant.soundbridges.service.logics.GetFileUploadUrlCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestHeader; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetFileUploadUrlController {

    @Autowired
    private GetFileUploadUrlCustomizeService getFileUploadUrlCustomizeService;

    @PostMapping("/rest/getFileUploadUrl")
    public FileUploadRecordRspStructure getFileUploadUrl(@RequestBody FileUploadRecordVoStructure vo, @RequestHeader(required = true) String traceId, @RequestHeader(required = true) String timestamp) throws Exception {
        return getFileUploadUrlCustomizeService.getFileUploadUrl(vo, traceId, timestamp);
    } 

}
