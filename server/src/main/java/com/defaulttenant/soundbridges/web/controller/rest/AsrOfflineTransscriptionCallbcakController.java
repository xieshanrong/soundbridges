package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.AsrCallBackParamStructure; 
import com.defaulttenant.soundbridges.service.logics.GetAsROfflineTranscriptionCallbackCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestParam; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AsrOfflineTransscriptionCallbcakController {

    @Autowired
    private GetAsROfflineTranscriptionCallbackCustomizeService getAsROfflineTranscriptionCallbackCustomizeService;

    @PostMapping("/rest/AsrOfflineTransscriptionCallbcak")
    public String AsrOfflineTransscriptionCallbcak(@RequestBody AsrCallBackParamStructure AsrParam, @RequestParam(required = true) String userId) throws Exception {
        return getAsROfflineTranscriptionCallbackCustomizeService.getAsROfflineTranscriptionCallback(AsrParam, userId);
    } 

}
