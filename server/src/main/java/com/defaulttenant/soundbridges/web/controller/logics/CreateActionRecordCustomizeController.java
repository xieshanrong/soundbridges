package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CreateActionRecordCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateActionRecordCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateActionRecordCustomizeController {

    @Autowired
    private CreateActionRecordCustomizeService createActionRecordCustomizeService;

    @PostMapping("/api/lcplogics/createActionRecord")
    public void createActionRecord(@RequestBody CreateActionRecordCustomizeControllerDto body) throws Exception {
        createActionRecordCustomizeService.createActionRecord(body.getParam());
    } 

}
