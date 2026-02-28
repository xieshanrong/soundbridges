package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetWxSchemeCodeCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetWxSchemeCodeCustomizeController {

    @Autowired
    private GetWxSchemeCodeCustomizeService getWxSchemeCodeCustomizeService;

    @PostMapping("/api/lcplogics/getWxSchemeCode")
    public ApiReturn<String> getWxSchemeCode() throws Exception {
        return ApiReturn.of(getWxSchemeCodeCustomizeService.getWxSchemeCode());
    } 

}
