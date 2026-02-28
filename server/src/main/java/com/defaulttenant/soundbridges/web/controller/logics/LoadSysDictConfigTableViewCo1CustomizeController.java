package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F4E4C1787EF5F5FD83F0C039AEB32302; 
import com.defaulttenant.soundbridges.service.logics.LoadSysDictConfigTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadSysDictConfigTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadSysDictConfigTableViewCo1CustomizeController {

    @Autowired
    private LoadSysDictConfigTableViewCo1CustomizeService loadSysDictConfigTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadSysDictConfigTableViewCo1")
    public ApiReturn<AnonymousStructure_F4E4C1787EF5F5FD83F0C039AEB32302> loadSysDictConfigTableViewCo1(@RequestBody LoadSysDictConfigTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadSysDictConfigTableViewCo1CustomizeService.loadSysDictConfigTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
