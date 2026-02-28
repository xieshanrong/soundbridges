package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F7CF34881B67FBDDC5659AECCA7F8AE0; 
import com.defaulttenant.soundbridges.service.logics.LoadProgressAndSendSmsTableViewCo2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadProgressAndSendSmsTableViewCo2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadProgressAndSendSmsTableViewCo2CustomizeController {

    @Autowired
    private LoadProgressAndSendSmsTableViewCo2CustomizeService loadProgressAndSendSmsTableViewCo2CustomizeService;

    @PostMapping("/api/lcplogics/loadProgressAndSendSmsTableViewCo2")
    public ApiReturn<AnonymousStructure_F7CF34881B67FBDDC5659AECCA7F8AE0> loadProgressAndSendSmsTableViewCo2(@RequestBody LoadProgressAndSendSmsTableViewCo2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadProgressAndSendSmsTableViewCo2CustomizeService.loadProgressAndSendSmsTableViewCo2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
