package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetWxUrlLinkCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetWxUrlLinkCustomizeController {

    @Autowired
    private GetWxUrlLinkCustomizeService getWxUrlLinkCustomizeService;

    @PostMapping("/api/lcplogics/getWxUrlLink")
    public ApiReturn<String> getWxUrlLink() throws Exception {
        return ApiReturn.of(getWxUrlLinkCustomizeService.getWxUrlLink());
    } 

}
