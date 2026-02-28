package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.NewCallRspStructure; 
import com.defaulttenant.soundbridges.service.logics.GetInfoByReqIdCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetInfoByReqIdController {

    @Autowired
    private GetInfoByReqIdCustomizeService getInfoByReqIdCustomizeService;

    @PostMapping("/rest/getInfoByReqId")
    public NewCallRspStructure getInfoByReqId(@RequestBody NewCallReqStructure req) throws Exception {
        return getInfoByReqIdCustomizeService.getInfoByReqId(req);
    } 

}
