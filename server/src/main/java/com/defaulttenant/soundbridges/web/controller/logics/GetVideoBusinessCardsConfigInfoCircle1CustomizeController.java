package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetVideoBusinessCardsConfigInfoCircle1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetVideoBusinessCardsConfigInfoCircle1CustomizeController {

    @Autowired
    private GetVideoBusinessCardsConfigInfoCircle1CustomizeService getVideoBusinessCardsConfigInfoCircle1CustomizeService;

    @PostMapping("/api/lcplogics/getVideoBusinessCardsConfigInfoCircle1")
    public ApiReturn<Long> getVideoBusinessCardsConfigInfoCircle1() throws Exception {
        return ApiReturn.of(getVideoBusinessCardsConfigInfoCircle1CustomizeService.getVideoBusinessCardsConfigInfoCircle1());
    } 

}
