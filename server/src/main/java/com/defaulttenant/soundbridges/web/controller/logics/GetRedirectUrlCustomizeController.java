package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetRedirectUrlCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetRedirectUrlCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetRedirectUrlCustomizeController {

    @Autowired
    private GetRedirectUrlCustomizeService getRedirectUrlCustomizeService;

    @PostMapping("/api/lcplogics/getRedirectUrl")
    public ApiReturn<String> getRedirectUrl(@RequestBody GetRedirectUrlCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getRedirectUrlCustomizeService.getRedirectUrl(body.getPageName()));
    } 

}
