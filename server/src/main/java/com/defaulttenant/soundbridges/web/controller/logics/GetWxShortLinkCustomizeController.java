package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetWxShortLinkCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetWxShortLinkCustomizeController {

    @Autowired
    private GetWxShortLinkCustomizeService getWxShortLinkCustomizeService;

    @PostMapping("/api/lcplogics/getWxShortLink")
    public ApiReturn<String> getWxShortLink() throws Exception {
        return ApiReturn.of(getWxShortLinkCustomizeService.getWxShortLink());
    } 

}
