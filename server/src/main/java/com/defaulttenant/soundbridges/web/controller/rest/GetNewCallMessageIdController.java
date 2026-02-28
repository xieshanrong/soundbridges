package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.NewCallRspStructure; 
import com.defaulttenant.soundbridges.service.logics.GetMessageIdCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetNewCallMessageIdController {

    @Autowired
    private GetMessageIdCustomizeService getMessageIdCustomizeService;

    @PostMapping("/rest/getNewCallMessageId")
    public NewCallRspStructure getNewCallMessageId(@RequestBody NewCallReqStructure vo) throws Exception {
        return getMessageIdCustomizeService.getMessageId(vo);
    } 

}
