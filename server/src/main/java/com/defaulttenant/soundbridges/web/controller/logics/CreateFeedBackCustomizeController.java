package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CreateFeedBackCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateFeedBackCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateFeedBackCustomizeController {

    @Autowired
    private CreateFeedBackCustomizeService createFeedBackCustomizeService;

    @PostMapping("/api/lcplogics/createFeedBack")
    public void createFeedBack(@RequestBody CreateFeedBackCustomizeControllerDto body) throws Exception {
        createFeedBackCustomizeService.createFeedBack(body.getFeedBack());
    } 

}
