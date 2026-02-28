package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity; 
import com.defaulttenant.soundbridges.service.logics.GetUserModalCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetUserModalCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetUserModalCustomizeController {

    @Autowired
    private GetUserModalCustomizeService getUserModalCustomizeService;

    @PostMapping("/api/lcplogics/getUserModal")
    public ApiReturn<UserModelSetEntity> getUserModal(@RequestBody GetUserModalCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getUserModalCustomizeService.getUserModal(body.getUserId()));
    } 

}
