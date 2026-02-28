package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetTestDemoCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetTestDemoCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetTestDemoCustomizeController {

    @Autowired
    private GetTestDemoCustomizeService getTestDemoCustomizeService;

    @PostMapping("/api/lcplogics/getTestDemo")
    public void getTestDemo(@RequestBody GetTestDemoCustomizeControllerDto body) throws Exception {
        getTestDemoCustomizeService.getTestDemo(body.getParam1());
    } 

}
