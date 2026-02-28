package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.InsertWhiteCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.InsertWhiteCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class InsertWhiteCustomizeController {

    @Autowired
    private InsertWhiteCustomizeService insertWhiteCustomizeService;

    @PostMapping("/api/lcplogics/insertWhite")
    public void insertWhite(@RequestBody InsertWhiteCustomizeControllerDto body) throws Exception {
        insertWhiteCustomizeService.insertWhite(body.getParam1());
    } 

}
