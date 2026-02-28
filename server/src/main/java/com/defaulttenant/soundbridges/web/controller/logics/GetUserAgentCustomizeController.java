package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_56C83F2AD39CAB87E6260D94EA9E4887; 
import com.defaulttenant.soundbridges.service.logics.GetUserAgentCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetUserAgentCustomizeController {

    @Autowired
    private GetUserAgentCustomizeService getUserAgentCustomizeService;

    @PostMapping("/api/lcplogics/getUserAgent")
    public ApiReturn<AnonymousStructure_56C83F2AD39CAB87E6260D94EA9E4887> getUserAgent() throws Exception {
        return ApiReturn.of(getUserAgentCustomizeService.getUserAgent());
    } 

}
