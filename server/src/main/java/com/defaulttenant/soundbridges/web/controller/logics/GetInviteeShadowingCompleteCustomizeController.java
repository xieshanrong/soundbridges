package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.GetInviteeShadowingCompleteReturnStructure; 
import com.defaulttenant.soundbridges.service.logics.GetInviteeShadowingCompleteCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetInviteeShadowingCompleteCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetInviteeShadowingCompleteCustomizeController {

    @Autowired
    private GetInviteeShadowingCompleteCustomizeService getInviteeShadowingCompleteCustomizeService;

    @PostMapping("/api/lcplogics/getInviteeShadowingComplete")
    public ApiReturn<GetInviteeShadowingCompleteReturnStructure> getInviteeShadowingComplete(@RequestBody GetInviteeShadowingCompleteCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getInviteeShadowingCompleteCustomizeService.getInviteeShadowingComplete(body.getUserId()));
    } 

}
