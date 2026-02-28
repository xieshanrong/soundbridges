package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CreateCallRecordsCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateCallRecordsCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateCallRecordsCustomizeController {

    @Autowired
    private CreateCallRecordsCustomizeService createCallRecordsCustomizeService;

    @PostMapping("/api/lcplogics/createCallRecords")
    public void createCallRecords(@RequestBody CreateCallRecordsCustomizeControllerDto body) throws Exception {
        createCallRecordsCustomizeService.createCallRecords(body.getDto());
    } 

}
