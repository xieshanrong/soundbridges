package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7FC70F6D68CDC77B443117AA33B860FD; 
import com.defaulttenant.soundbridges.service.logics.LoadProgressAndSendSmsTableViewCo3CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadProgressAndSendSmsTableViewCo3CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadProgressAndSendSmsTableViewCo3CustomizeController {

    @Autowired
    private LoadProgressAndSendSmsTableViewCo3CustomizeService loadProgressAndSendSmsTableViewCo3CustomizeService;

    @PostMapping("/api/lcplogics/loadProgressAndSendSmsTableViewCo3")
    public ApiReturn<AnonymousStructure_7FC70F6D68CDC77B443117AA33B860FD> loadProgressAndSendSmsTableViewCo3(@RequestBody LoadProgressAndSendSmsTableViewCo3CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadProgressAndSendSmsTableViewCo3CustomizeService.loadProgressAndSendSmsTableViewCo3(body.getPage(), body.getSize(), body.getSort(), body.getOrder()));
    } 

}
