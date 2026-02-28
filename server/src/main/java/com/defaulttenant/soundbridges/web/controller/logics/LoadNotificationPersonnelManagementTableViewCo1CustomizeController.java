package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_850F3A56D16AD65FADB10FF45A5FC165; 
import com.defaulttenant.soundbridges.service.logics.LoadNotificationPersonnelManagementTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadNotificationPersonnelManagementTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadNotificationPersonnelManagementTableViewCo1CustomizeController {

    @Autowired
    private LoadNotificationPersonnelManagementTableViewCo1CustomizeService loadNotificationPersonnelManagementTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadNotificationPersonnelManagementTableViewCo1")
    public ApiReturn<AnonymousStructure_850F3A56D16AD65FADB10FF45A5FC165> loadNotificationPersonnelManagementTableViewCo1(@RequestBody LoadNotificationPersonnelManagementTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadNotificationPersonnelManagementTableViewCo1CustomizeService.loadNotificationPersonnelManagementTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
