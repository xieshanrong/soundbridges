package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.AccuracyCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AccuracyCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AccuracyCustomizeController {

    @Autowired
    private AccuracyCustomizeService accuracyCustomizeService;

    @PostMapping("/api/lcplogics/accuracy")
    public ApiReturn<String> accuracy(@RequestBody AccuracyCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(accuracyCustomizeService.accuracy(body.getOriginalText(), body.getRecognizedText()));
    } 

}
