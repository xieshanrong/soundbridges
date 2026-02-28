package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_789EC9B0B3D34D6F809009BF88F6ED09; 
import com.defaulttenant.soundbridges.service.logics.LoadSoundUserSubtaskTableViewCo2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadSoundUserSubtaskTableViewCo2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadSoundUserSubtaskTableViewCo2CustomizeController {

    @Autowired
    private LoadSoundUserSubtaskTableViewCo2CustomizeService loadSoundUserSubtaskTableViewCo2CustomizeService;

    @PostMapping("/api/lcplogics/loadSoundUserSubtaskTableViewCo2")
    public ApiReturn<AnonymousStructure_789EC9B0B3D34D6F809009BF88F6ED09> loadSoundUserSubtaskTableViewCo2(@RequestBody LoadSoundUserSubtaskTableViewCo2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadSoundUserSubtaskTableViewCo2CustomizeService.loadSoundUserSubtaskTableViewCo2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getEndTime(), body.getStartTime()));
    } 

}
