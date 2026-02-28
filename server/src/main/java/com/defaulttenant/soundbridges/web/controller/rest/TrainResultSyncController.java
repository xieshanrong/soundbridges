package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.TrainResultSyncReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.TrainResultSyncRspStructure; 
import com.defaulttenant.soundbridges.service.logics.TrainResultSyncCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class TrainResultSyncController {

    @Autowired
    private TrainResultSyncCustomizeService trainResultSyncCustomizeService;

    @PostMapping("/rest/trainResultSync")
    public TrainResultSyncRspStructure trainResultSync(@RequestBody TrainResultSyncReqStructure vo) throws Exception {
        return trainResultSyncCustomizeService.trainResultSync(vo);
    } 

}
