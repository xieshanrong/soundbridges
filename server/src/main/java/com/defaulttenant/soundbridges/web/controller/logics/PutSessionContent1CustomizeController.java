package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.PutSessionContent1CustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.PutSessionContent1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class PutSessionContent1CustomizeController {

    @Autowired
    private PutSessionContent1CustomizeService putSessionContent1CustomizeService;

    @PostMapping("/api/lcplogics/putSessionContent1")
    public void putSessionContent1(@RequestBody PutSessionContent1CustomizeControllerDto body) throws Exception {
        putSessionContent1CustomizeService.putSessionContent1(body.getParam1());
    } 

}
