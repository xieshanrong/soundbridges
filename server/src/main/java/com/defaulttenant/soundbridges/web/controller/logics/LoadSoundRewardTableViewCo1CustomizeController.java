package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_91BC3F7D09FFFE3DCC3A2B3C8AF673BB; 
import com.defaulttenant.soundbridges.service.logics.LoadSoundRewardTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadSoundRewardTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadSoundRewardTableViewCo1CustomizeController {

    @Autowired
    private LoadSoundRewardTableViewCo1CustomizeService loadSoundRewardTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadSoundRewardTableViewCo1")
    public ApiReturn<AnonymousStructure_91BC3F7D09FFFE3DCC3A2B3C8AF673BB> loadSoundRewardTableViewCo1(@RequestBody LoadSoundRewardTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadSoundRewardTableViewCo1CustomizeService.loadSoundRewardTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getStartTime(), body.getEndTime()));
    } 

}
