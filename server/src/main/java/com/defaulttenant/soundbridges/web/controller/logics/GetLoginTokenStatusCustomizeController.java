package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.LoginTokenResultStructure; 
import com.defaulttenant.soundbridges.service.logics.GetLoginTokenStatusCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetLoginTokenStatusCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetLoginTokenStatusCustomizeController {

    @Autowired
    private GetLoginTokenStatusCustomizeService getLoginTokenStatusCustomizeService;

    @PostMapping("/api/lcplogics/getLoginTokenStatus")
    public ApiReturn<LoginTokenResultStructure> getLoginTokenStatus(@RequestBody GetLoginTokenStatusCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getLoginTokenStatusCustomizeService.getLoginTokenStatus(body.getUserId()));
    } 

}
