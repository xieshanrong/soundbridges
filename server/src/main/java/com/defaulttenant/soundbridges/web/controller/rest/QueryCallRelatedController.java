package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.CallRelReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.CallRelRspStructure; 
import com.defaulttenant.soundbridges.service.logics.QueryCallRelatedCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class QueryCallRelatedController {

    @Autowired
    private QueryCallRelatedCustomizeService queryCallRelatedCustomizeService;

    @PostMapping("/rest/queryCallRelated")
    public CallRelRspStructure queryCallRelated(@RequestBody CallRelReqStructure vo) throws Exception {
        return queryCallRelatedCustomizeService.queryCallRelated(vo);
    } 

}
