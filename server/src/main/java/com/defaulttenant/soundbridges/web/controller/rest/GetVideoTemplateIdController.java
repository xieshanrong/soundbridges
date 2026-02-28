package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.NewCallRspStructure; 
import com.defaulttenant.soundbridges.service.logics.GetVideoTemplateIdCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetVideoTemplateIdController {

    @Autowired
    private GetVideoTemplateIdCustomizeService getVideoTemplateIdCustomizeService;

    @PostMapping("/rest/getVideoTemplateId")
    public NewCallRspStructure getVideoTemplateId(@RequestBody NewCallReqStructure vo) throws Exception {
        return getVideoTemplateIdCustomizeService.getVideoTemplateId(vo);
    } 

}
