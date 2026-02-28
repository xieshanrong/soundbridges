package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_086AE94764125DB1F6045C447752598B; 
import com.defaulttenant.soundbridges.service.logics.LoadSoundBridgesTempTokenTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadSoundBridgesTempTokenTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadSoundBridgesTempTokenTableViewCo1CustomizeController {

    @Autowired
    private LoadSoundBridgesTempTokenTableViewCo1CustomizeService loadSoundBridgesTempTokenTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadSoundBridgesTempTokenTableViewCo1")
    public ApiReturn<AnonymousStructure_086AE94764125DB1F6045C447752598B> loadSoundBridgesTempTokenTableViewCo1(@RequestBody LoadSoundBridgesTempTokenTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadSoundBridgesTempTokenTableViewCo1CustomizeService.loadSoundBridgesTempTokenTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getStartTime(), body.getEndTime()));
    } 

}
