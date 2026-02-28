package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.VoiceResultStructure; 
import com.defaulttenant.soundbridges.service.logics.VoiceCloningIntegrationCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.VoiceCloningIntegrationCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class VoiceCloningIntegrationCustomizeController {

    @Autowired
    private VoiceCloningIntegrationCustomizeService voiceCloningIntegrationCustomizeService;

    @PostMapping("/api/lcplogics/voiceCloningIntegration")
    public ApiReturn<VoiceResultStructure> voiceCloningIntegration(@RequestBody VoiceCloningIntegrationCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(voiceCloningIntegrationCustomizeService.voiceCloningIntegration(body.getTemplateId()));
    } 

}
