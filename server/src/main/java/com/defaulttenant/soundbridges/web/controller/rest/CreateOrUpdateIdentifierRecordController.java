package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.service.logics.CreateOrUpdateIdentifierRecordCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateOrUpdateIdentifierRecordController {

    @Autowired
    private CreateOrUpdateIdentifierRecordCustomizeService createOrUpdateIdentifierRecordCustomizeService;

    @PostMapping("/rest/createOrUpdateIdentifierRecord")
    public void createOrUpdateIdentifierRecord(@RequestBody NewCallReqStructure req) throws Exception {
        createOrUpdateIdentifierRecordCustomizeService.createOrUpdateIdentifierRecord(req);
    } 

}
