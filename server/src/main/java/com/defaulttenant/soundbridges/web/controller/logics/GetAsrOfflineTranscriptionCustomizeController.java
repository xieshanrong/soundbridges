package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo.ApiReturnOfGetSubmitStructure; 
import com.defaulttenant.soundbridges.service.logics.GetAsrOfflineTranscriptionCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetAsrOfflineTranscriptionCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetAsrOfflineTranscriptionCustomizeController {

    @Autowired
    private GetAsrOfflineTranscriptionCustomizeService getAsrOfflineTranscriptionCustomizeService;

    @PostMapping("/api/lcplogics/getAsrOfflineTranscription")
    public ApiReturn<ApiReturnOfGetSubmitStructure> getAsrOfflineTranscription(@RequestBody GetAsrOfflineTranscriptionCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getAsrOfflineTranscriptionCustomizeService.getAsrOfflineTranscription(body.getAsrParam()));
    } 

}
