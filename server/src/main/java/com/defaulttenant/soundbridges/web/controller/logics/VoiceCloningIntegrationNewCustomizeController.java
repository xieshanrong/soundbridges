package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.VoiceResultStructure; 
import com.defaulttenant.soundbridges.service.logics.VoiceCloningIntegrationNewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.VoiceCloningIntegrationNewCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class VoiceCloningIntegrationNewCustomizeController {

    @Autowired
    private VoiceCloningIntegrationNewCustomizeService voiceCloningIntegrationNewCustomizeService;

    @PostMapping("/api/lcplogics/voiceCloningIntegrationNew")
    public ApiReturn<VoiceResultStructure> voiceCloningIntegrationNew(@RequestBody VoiceCloningIntegrationNewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(voiceCloningIntegrationNewCustomizeService.voiceCloningIntegrationNew(body.getTemplateId()));
    } 

}
