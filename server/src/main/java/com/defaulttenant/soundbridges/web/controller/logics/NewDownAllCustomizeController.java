package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.NewDownAllCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.NewDownAllCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class NewDownAllCustomizeController {

    @Autowired
    private NewDownAllCustomizeService newDownAllCustomizeService;

    @PostMapping("/api/lcplogics/newDownAll")
    public void newDownAll(@RequestBody NewDownAllCustomizeControllerDto body) throws Exception {
        newDownAllCustomizeService.newDownAll(body.getPhone(), body.getStartTime(), body.getEndTime());
    } 

}
