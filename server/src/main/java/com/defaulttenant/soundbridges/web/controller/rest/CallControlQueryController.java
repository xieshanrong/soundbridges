package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.CallControlQueryReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.CallControlQueryRspStructure; 
import com.defaulttenant.soundbridges.service.logics.CallControlQueryCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CallControlQueryController {

    @Autowired
    private CallControlQueryCustomizeService callControlQueryCustomizeService;

    @PostMapping("/rest/callControlQuery")
    public CallControlQueryRspStructure callControlQuery(@RequestBody CallControlQueryReqStructure vo) throws Exception {
        return callControlQueryCustomizeService.callControlQuery(vo);
    } 

}
