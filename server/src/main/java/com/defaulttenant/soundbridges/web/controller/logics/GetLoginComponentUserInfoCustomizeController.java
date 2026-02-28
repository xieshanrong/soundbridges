package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.ResultStructure; 
import com.defaulttenant.soundbridges.service.logics.GetLoginComponentUserInfoCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetLoginComponentUserInfoCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetLoginComponentUserInfoCustomizeController {

    @Autowired
    private GetLoginComponentUserInfoCustomizeService getLoginComponentUserInfoCustomizeService;

    @PostMapping("/api/lcplogics/getLoginComponentUserInfo")
    public ApiReturn<ResultStructure> getLoginComponentUserInfo(@RequestBody GetLoginComponentUserInfoCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getLoginComponentUserInfoCustomizeService.getLoginComponentUserInfo(body.getSso_token()));
    } 

}
