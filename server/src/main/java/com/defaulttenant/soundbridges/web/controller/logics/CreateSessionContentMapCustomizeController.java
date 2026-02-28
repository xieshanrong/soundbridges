package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CreateSessionContentMapCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateSessionContentMapCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateSessionContentMapCustomizeController {

    @Autowired
    private CreateSessionContentMapCustomizeService createSessionContentMapCustomizeService;

    @PostMapping("/api/lcplogics/createSessionContentMap")
    public ApiReturn<Boolean> createSessionContentMap(@RequestBody CreateSessionContentMapCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createSessionContentMapCustomizeService.createSessionContentMap(body.getParam1()));
    } 

}
