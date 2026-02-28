package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.SoundBridgesTempTokenResetStateCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.SoundBridgesTempTokenResetStateCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class SoundBridgesTempTokenResetStateCustomizeController {

    @Autowired
    private SoundBridgesTempTokenResetStateCustomizeService soundBridgesTempTokenResetStateCustomizeService;

    @PostMapping("/api/lcplogics/soundBridgesTempTokenResetState")
    public ApiReturn<Map<String, String>> soundBridgesTempTokenResetState(@RequestBody SoundBridgesTempTokenResetStateCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(soundBridgesTempTokenResetStateCustomizeService.soundBridgesTempTokenResetState(body.getSoundBridgesTempTokenStructure()));
    } 

}
