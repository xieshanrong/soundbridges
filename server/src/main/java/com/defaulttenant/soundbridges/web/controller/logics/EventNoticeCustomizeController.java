package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.EventNoticeCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.EventNoticeCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class EventNoticeCustomizeController {

    @Autowired
    private EventNoticeCustomizeService eventNoticeCustomizeService;

    @PostMapping("/api/lcplogics/eventNotice")
    public void eventNotice(@RequestBody EventNoticeCustomizeControllerDto body) throws Exception {
        eventNoticeCustomizeService.eventNotice(body.getContent(), body.getType());
    } 

}
