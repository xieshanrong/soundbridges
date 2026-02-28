package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.DeleteCloudDiskRecordByUserIdCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DeleteCloudDiskRecordByUserIdCustomizeController {

    @Autowired
    private DeleteCloudDiskRecordByUserIdCustomizeService deleteCloudDiskRecordByUserIdCustomizeService;

    @PostMapping("/api/lcplogics/deleteCloudDiskRecordByUserId")
    public void deleteCloudDiskRecordByUserId() throws Exception {
        deleteCloudDiskRecordByUserIdCustomizeService.deleteCloudDiskRecordByUserId();
    } 

}
