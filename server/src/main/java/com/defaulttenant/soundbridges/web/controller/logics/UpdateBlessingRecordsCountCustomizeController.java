package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.UpdateBlessingRecordsCountCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.UpdateBlessingRecordsCountCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class UpdateBlessingRecordsCountCustomizeController {

    @Autowired
    private UpdateBlessingRecordsCountCustomizeService updateBlessingRecordsCountCustomizeService;

    @PostMapping("/api/lcplogics/updateBlessingRecordsCount")
    public void updateBlessingRecordsCount(@RequestBody UpdateBlessingRecordsCountCustomizeControllerDto body) throws Exception {
        updateBlessingRecordsCountCustomizeService.updateBlessingRecordsCount(body.getBlessingRecordId(), body.getTaskId(), body.getType());
    } 

}
