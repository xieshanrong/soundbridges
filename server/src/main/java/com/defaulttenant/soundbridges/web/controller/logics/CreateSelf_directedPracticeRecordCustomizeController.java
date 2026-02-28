package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CreateSelf_directedPracticeRecordCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateSelf_directedPracticeRecordCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateSelf_directedPracticeRecordCustomizeController {

    @Autowired
    private CreateSelf_directedPracticeRecordCustomizeService createSelf_directedPracticeRecordCustomizeService;

    @PostMapping("/api/lcplogics/CreateSelf_directedPracticeRecord")
    public void createSelf_directedPracticeRecord(@RequestBody CreateSelf_directedPracticeRecordCustomizeControllerDto body) throws Exception {
        createSelf_directedPracticeRecordCustomizeService.createSelf_directedPracticeRecord(body.getCatalogId(), body.getRecordAttachmentUrl(), body.getTxtUrl());
    } 

}
