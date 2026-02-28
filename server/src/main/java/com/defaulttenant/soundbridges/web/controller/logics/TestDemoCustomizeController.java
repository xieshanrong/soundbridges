package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.TestDemoCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.TestDemoCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class TestDemoCustomizeController {

    @Autowired
    private TestDemoCustomizeService testDemoCustomizeService;

    @PostMapping("/api/lcplogics/testDemo")
    public void testDemo(@RequestBody TestDemoCustomizeControllerDto body) throws Exception {
        testDemoCustomizeService.testDemo(body.getParam2());
    } 

}
