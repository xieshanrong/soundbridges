package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_72B8E5F6F7962AF671DD1BCBD2398C13; 
import com.defaulttenant.soundbridges.service.logics.GetGDMConfigInfoCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetGDMConfigInfoCustomizeController {

    @Autowired
    private GetGDMConfigInfoCustomizeService getGDMConfigInfoCustomizeService;

    @PostMapping("/api/lcplogics/getGDMConfigInfo")
    public ApiReturn<List<AnonymousStructure_72B8E5F6F7962AF671DD1BCBD2398C13>> getGDMConfigInfo() throws Exception {
        return ApiReturn.of(getGDMConfigInfoCustomizeService.getGDMConfigInfo());
    } 

}
