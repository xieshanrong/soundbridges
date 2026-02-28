package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.CreateSessionContentDataStructure; 
import com.defaulttenant.soundbridges.service.logics.CreateSessionContentCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateSessionContentCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateSessionContentCustomizeController {

    @Autowired
    private CreateSessionContentCustomizeService createSessionContentCustomizeService;

    @PostMapping("/api/lcplogics/createSessionContent")
    public ApiReturn<CreateSessionContentDataStructure> createSessionContent(@RequestBody CreateSessionContentCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createSessionContentCustomizeService.createSessionContent(body.getParam1()));
    } 

}
