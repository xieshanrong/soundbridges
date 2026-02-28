package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.DelBlessingRecordsByIdCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.DelBlessingRecordsByIdCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DelBlessingRecordsByIdCustomizeController {

    @Autowired
    private DelBlessingRecordsByIdCustomizeService delBlessingRecordsByIdCustomizeService;

    @PostMapping("/api/lcplogics/delBlessingRecordsById")
    public void delBlessingRecordsById(@RequestBody DelBlessingRecordsByIdCustomizeControllerDto body) throws Exception {
        delBlessingRecordsByIdCustomizeService.delBlessingRecordsById(body.getBrId());
    } 

}
