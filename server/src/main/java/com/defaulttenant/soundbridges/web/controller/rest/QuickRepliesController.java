package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.QuickReplyReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.QuickReplyRspStructure; 
import com.defaulttenant.soundbridges.service.logics.QuickRepliesCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class QuickRepliesController {

    @Autowired
    private QuickRepliesCustomizeService quickRepliesCustomizeService;

    @PostMapping("/rest/quickReplies")
    public QuickReplyRspStructure quickReplies(@RequestBody QuickReplyReqStructure req) throws Exception {
        return quickRepliesCustomizeService.quickReplies(req);
    } 

}
