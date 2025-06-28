package com.defaulttenant.soundbridges.web.controller.rest; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfNewCallTokenStructure; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.service.logics.NewCallTokenCustomizeService; 

@RestController
public class GetNewCallTokenController {

    @Autowired
    private NewCallTokenCustomizeService newCallTokenCustomizeService;

    @PostMapping("/rest/getNewCallToken")
    public ApiReturnOfNewCallTokenStructure getNewCallToken() throws Exception {
        return newCallTokenCustomizeService.newCallToken();
    } 

}
