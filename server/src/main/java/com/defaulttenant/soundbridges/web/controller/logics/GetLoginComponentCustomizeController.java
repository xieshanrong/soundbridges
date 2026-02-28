package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.ResultStructure; 
import com.defaulttenant.soundbridges.service.logics.GetLoginComponentCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetLoginComponentCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetLoginComponentCustomizeController {

    @Autowired
    private GetLoginComponentCustomizeService getLoginComponentCustomizeService;

    @PostMapping("/api/lcplogics/getLoginComponent")
    public ApiReturn<ResultStructure> getLoginComponent(@RequestBody GetLoginComponentCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getLoginComponentCustomizeService.getLoginComponent(body.getToken(), body.getLoginId(), body.getCode()));
    } 

}
