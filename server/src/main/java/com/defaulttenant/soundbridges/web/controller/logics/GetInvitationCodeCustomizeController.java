package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetInvitationCodeCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetInvitationCodeCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetInvitationCodeCustomizeController {

    @Autowired
    private GetInvitationCodeCustomizeService getInvitationCodeCustomizeService;

    @PostMapping("/api/lcplogics/getInvitationCode")
    public ApiReturn<Map<String, String>> getInvitationCode(@RequestBody GetInvitationCodeCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getInvitationCodeCustomizeService.getInvitationCode(body.getUserId()));
    } 

}
