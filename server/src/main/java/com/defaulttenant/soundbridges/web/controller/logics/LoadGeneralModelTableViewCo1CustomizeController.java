package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_001955AFCFE2B684C40D44F28A8F4228; 
import com.defaulttenant.soundbridges.service.logics.LoadGeneralModelTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadGeneralModelTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadGeneralModelTableViewCo1CustomizeController {

    @Autowired
    private LoadGeneralModelTableViewCo1CustomizeService loadGeneralModelTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadGeneralModelTableViewCo1")
    public ApiReturn<AnonymousStructure_001955AFCFE2B684C40D44F28A8F4228> loadGeneralModelTableViewCo1(@RequestBody LoadGeneralModelTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadGeneralModelTableViewCo1CustomizeService.loadGeneralModelTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
