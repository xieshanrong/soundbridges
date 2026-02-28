package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.NewCallRspStructure; 
import com.defaulttenant.soundbridges.service.logics.GetAudioStreamUrlCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetAudioStreamUrlController {

    @Autowired
    private GetAudioStreamUrlCustomizeService getAudioStreamUrlCustomizeService;

    @PostMapping("/rest/getAudioStreamUrl")
    public NewCallRspStructure getAudioStreamUrl(@RequestBody NewCallReqStructure req) throws Exception {
        return getAudioStreamUrlCustomizeService.getAudioStreamUrl(req);
    } 

}
