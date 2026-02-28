package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetCloudTokenCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCloudTokenCustomizeController {

    @Autowired
    private GetCloudTokenCustomizeService getCloudTokenCustomizeService;

    @PostMapping("/api/lcplogics/getCloudToken")
    public void getCloudToken() throws Exception {
        getCloudTokenCustomizeService.getCloudToken();
    } 

}
