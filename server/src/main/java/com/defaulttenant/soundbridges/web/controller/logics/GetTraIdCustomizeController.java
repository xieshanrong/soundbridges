package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetTraIdCustomizeController {

    @Autowired
    private GetTraIdService getTraIdService;

    @PostMapping("/api/lcplogics/getTraId")
    public ApiReturn<String> getTraId() throws Exception {
        return ApiReturn.of(getTraIdService.getTraId());
    } 

}
