package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.FetchGeneralModelUrlCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class FetchGeneralModelUrlCustomizeController {

    @Autowired
    private FetchGeneralModelUrlCustomizeService fetchGeneralModelUrlCustomizeService;

    @PostMapping("/api/lcplogics/fetchGeneralModelUrl")
    public ApiReturn<String> fetchGeneralModelUrl() throws Exception {
        return ApiReturn.of(fetchGeneralModelUrlCustomizeService.fetchGeneralModelUrl());
    } 

}
