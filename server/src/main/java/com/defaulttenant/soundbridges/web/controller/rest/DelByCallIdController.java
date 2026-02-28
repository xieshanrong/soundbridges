package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.CallRelReqStructure; 
import com.defaulttenant.soundbridges.service.logics.DelByCallIdCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DelByCallIdController {

    @Autowired
    private DelByCallIdCustomizeService delByCallIdCustomizeService;

    @PostMapping("/rest/delByCallId")
    public void delByCallId(@RequestBody CallRelReqStructure vo) throws Exception {
        delByCallIdCustomizeService.delByCallId(vo);
    } 

}
