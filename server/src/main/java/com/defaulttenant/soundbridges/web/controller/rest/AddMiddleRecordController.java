package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.MiddleNumRecordVoStructure; 
import com.defaulttenant.soundbridges.service.logics.AddMiddleRecordCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AddMiddleRecordController {

    @Autowired
    private AddMiddleRecordCustomizeService addMiddleRecordCustomizeService;

    @PostMapping("/rest/addMiddleRecord")
    public void addMiddleRecord(@RequestBody MiddleNumRecordVoStructure vo) throws Exception {
        addMiddleRecordCustomizeService.addMiddleRecord(vo);
    } 

}
