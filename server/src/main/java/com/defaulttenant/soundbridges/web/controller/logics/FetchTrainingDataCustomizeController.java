package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.FetchTrainingDataCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class FetchTrainingDataCustomizeController {

    @Autowired
    private FetchTrainingDataCustomizeService fetchTrainingDataCustomizeService;

    @PostMapping("/api/lcplogics/fetchTrainingData")
    public void fetchTrainingData() throws Exception {
        fetchTrainingDataCustomizeService.fetchTrainingData();
    } 

}
