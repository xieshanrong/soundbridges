package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.WxLoginParamStructure; 
import com.defaulttenant.soundbridges.service.logics.TouristLoginCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class TouristLoginCustomizeController {

    @Autowired
    private TouristLoginCustomizeService touristLoginCustomizeService;

    @PostMapping("/api/lcplogics/touristLogin")
    public ApiReturn<WxLoginParamStructure> touristLogin() throws Exception {
        return ApiReturn.of(touristLoginCustomizeService.touristLogin());
    } 

}
