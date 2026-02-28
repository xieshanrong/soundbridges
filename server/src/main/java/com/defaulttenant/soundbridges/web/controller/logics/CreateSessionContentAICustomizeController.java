package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.CreateSessionContentAIDataStructure; 
import com.defaulttenant.soundbridges.service.logics.CreateSessionContentAICustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateSessionContentAICustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateSessionContentAICustomizeController {

    @Autowired
    private CreateSessionContentAICustomizeService createSessionContentAICustomizeService;

    @PostMapping("/api/lcplogics/createSessionContentAI")
    public ApiReturn<CreateSessionContentAIDataStructure> createSessionContentAI(@RequestBody CreateSessionContentAICustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createSessionContentAICustomizeService.createSessionContentAI(body.getParam2()));
    } 

}
