package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0F5DF2C760DC8A55F7FD81DF00112275; 
import com.defaulttenant.soundbridges.service.logics.LoadInvitationCodeRecordTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadInvitationCodeRecordTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadInvitationCodeRecordTableViewCo1CustomizeController {

    @Autowired
    private LoadInvitationCodeRecordTableViewCo1CustomizeService loadInvitationCodeRecordTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadInvitationCodeRecordTableViewCo1")
    public ApiReturn<AnonymousStructure_0F5DF2C760DC8A55F7FD81DF00112275> loadInvitationCodeRecordTableViewCo1(@RequestBody LoadInvitationCodeRecordTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadInvitationCodeRecordTableViewCo1CustomizeService.loadInvitationCodeRecordTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
