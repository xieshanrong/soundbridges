package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_08076F67CCC78C5D20BD57F3CD23A19E; 
import com.defaulttenant.soundbridges.service.logics.LoadBurialPointInforTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadBurialPointInforTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadBurialPointInforTableViewCo1CustomizeController {

    @Autowired
    private LoadBurialPointInforTableViewCo1CustomizeService loadBurialPointInforTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadBurialPointInforTableViewCo1")
    public ApiReturn<AnonymousStructure_08076F67CCC78C5D20BD57F3CD23A19E> loadBurialPointInforTableViewCo1(@RequestBody LoadBurialPointInforTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadBurialPointInforTableViewCo1CustomizeService.loadBurialPointInforTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getEndTime(), body.getStartTime()));
    } 

}
