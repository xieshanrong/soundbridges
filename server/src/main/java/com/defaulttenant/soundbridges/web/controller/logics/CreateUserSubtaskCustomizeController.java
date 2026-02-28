package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.service.logics.CreateUserSubtaskCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateUserSubtaskCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateUserSubtaskCustomizeController {

    @Autowired
    private CreateUserSubtaskCustomizeService createUserSubtaskCustomizeService;

    @PostMapping("/api/lcplogics/createUserSubtask")
    public ApiReturn<StandardReturnStructure> createUserSubtask(@RequestBody CreateUserSubtaskCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createUserSubtaskCustomizeService.createUserSubtask(body.getStatus(), body.getTaskId(), body.getMaterialId()));
    } 

}
