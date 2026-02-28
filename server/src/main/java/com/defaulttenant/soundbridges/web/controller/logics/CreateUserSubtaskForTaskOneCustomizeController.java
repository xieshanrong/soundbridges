package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CreateUserSubtaskForTaskOneCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateUserSubtaskForTaskOneCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateUserSubtaskForTaskOneCustomizeController {

    @Autowired
    private CreateUserSubtaskForTaskOneCustomizeService createUserSubtaskForTaskOneCustomizeService;

    @PostMapping("/api/lcplogics/createUserSubtaskForTaskOne")
    public void createUserSubtaskForTaskOne(@RequestBody CreateUserSubtaskForTaskOneCustomizeControllerDto body) throws Exception {
        createUserSubtaskForTaskOneCustomizeService.createUserSubtaskForTaskOne(body.getUserid());
    } 

}
