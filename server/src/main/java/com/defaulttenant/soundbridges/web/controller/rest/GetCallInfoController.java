package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.NewCallRspStructure; 
import com.defaulttenant.soundbridges.service.logics.GetCallInfoCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCallInfoController {

    @Autowired
    private GetCallInfoCustomizeService getCallInfoCustomizeService;

    @PostMapping("/rest/getCallInfo")
    public NewCallRspStructure getCallInfo(@RequestBody NewCallReqStructure vo) throws Exception {
        return getCallInfoCustomizeService.getCallInfo(vo);
    } 

}
