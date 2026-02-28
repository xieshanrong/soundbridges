package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.ResultStructure; 
import com.defaulttenant.soundbridges.service.logics.GetLoginComponentUserInfoH5CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetLoginComponentUserInfoH5CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetLoginComponentUserInfoH5CustomizeController {

    @Autowired
    private GetLoginComponentUserInfoH5CustomizeService getLoginComponentUserInfoH5CustomizeService;

    @PostMapping("/api/lcplogics/getLoginComponentUserInfoH5")
    public ApiReturn<ResultStructure> getLoginComponentUserInfoH5(@RequestBody GetLoginComponentUserInfoH5CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getLoginComponentUserInfoH5CustomizeService.getLoginComponentUserInfoH5(body.getSso_token()));
    } 

}
