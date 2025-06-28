package com.defaulttenant.soundbridges.web.controller.rest; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.domain.structure.NewCallRspStructure; 
import com.defaulttenant.soundbridges.service.logics.GetMessageIdCustomizeService; 

@RestController
public class GetNewCallMessageIdController {

    @Autowired
    private GetMessageIdCustomizeService getMessageIdCustomizeService;

    @PostMapping("/rest/getNewCallMessageId")
    public NewCallRspStructure getNewCallMessageId(@RequestBody NewCallReqStructure vo) throws Exception {
        return getMessageIdCustomizeService.getMessageId(vo);
    } 

}
