package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F99A3D43FD7BD52C4DEDDCF4DA66B6B5; 
import com.defaulttenant.soundbridges.service.logics.LoadSendSmsRecordTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadSendSmsRecordTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadSendSmsRecordTableViewCo1CustomizeController {

    @Autowired
    private LoadSendSmsRecordTableViewCo1CustomizeService loadSendSmsRecordTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadSendSmsRecordTableViewCo1")
    public ApiReturn<AnonymousStructure_F99A3D43FD7BD52C4DEDDCF4DA66B6B5> loadSendSmsRecordTableViewCo1(@RequestBody LoadSendSmsRecordTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadSendSmsRecordTableViewCo1CustomizeService.loadSendSmsRecordTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getStartTime(), body.getEndTime(), body.getPhone()));
    } 

}
