package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_05385CB5349C64FAB44568FACDE281FE; 
import com.defaulttenant.soundbridges.service.logics.LoadUserCancelRecordTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadUserCancelRecordTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadUserCancelRecordTableViewCo1CustomizeController {

    @Autowired
    private LoadUserCancelRecordTableViewCo1CustomizeService loadUserCancelRecordTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadUserCancelRecordTableViewCo1")
    public ApiReturn<AnonymousStructure_05385CB5349C64FAB44568FACDE281FE> loadUserCancelRecordTableViewCo1(@RequestBody LoadUserCancelRecordTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadUserCancelRecordTableViewCo1CustomizeService.loadUserCancelRecordTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
