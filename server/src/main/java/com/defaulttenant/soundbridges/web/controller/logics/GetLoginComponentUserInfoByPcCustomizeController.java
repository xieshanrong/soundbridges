package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.ResultStructure; 
import com.defaulttenant.soundbridges.service.logics.GetLoginComponentUserInfoByPcCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetLoginComponentUserInfoByPcCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetLoginComponentUserInfoByPcCustomizeController {

    @Autowired
    private GetLoginComponentUserInfoByPcCustomizeService getLoginComponentUserInfoByPcCustomizeService;

    @PostMapping("/api/lcplogics/getLoginComponentUserInfoByPc")
    public ApiReturn<ResultStructure> getLoginComponentUserInfoByPc(@RequestBody GetLoginComponentUserInfoByPcCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getLoginComponentUserInfoByPcCustomizeService.getLoginComponentUserInfoByPc(body.getToken()));
    } 

}
