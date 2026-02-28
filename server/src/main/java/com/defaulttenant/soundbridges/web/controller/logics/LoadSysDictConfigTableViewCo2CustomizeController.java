package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_346B847EB3F9BCFF25D9AA6FBB73C3E6; 
import com.defaulttenant.soundbridges.service.logics.LoadSysDictConfigTableViewCo2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadSysDictConfigTableViewCo2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadSysDictConfigTableViewCo2CustomizeController {

    @Autowired
    private LoadSysDictConfigTableViewCo2CustomizeService loadSysDictConfigTableViewCo2CustomizeService;

    @PostMapping("/api/lcplogics/loadSysDictConfigTableViewCo2")
    public ApiReturn<AnonymousStructure_346B847EB3F9BCFF25D9AA6FBB73C3E6> loadSysDictConfigTableViewCo2(@RequestBody LoadSysDictConfigTableViewCo2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadSysDictConfigTableViewCo2CustomizeService.loadSysDictConfigTableViewCo2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
