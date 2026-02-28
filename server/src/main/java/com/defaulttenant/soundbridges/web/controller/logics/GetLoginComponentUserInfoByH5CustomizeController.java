package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.ResultStructure; 
import com.defaulttenant.soundbridges.service.logics.GetLoginComponentUserInfoByH5CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetLoginComponentUserInfoByH5CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetLoginComponentUserInfoByH5CustomizeController {

    @Autowired
    private GetLoginComponentUserInfoByH5CustomizeService getLoginComponentUserInfoByH5CustomizeService;

    @PostMapping("/api/lcplogics/getLoginComponentUserInfoByH5")
    public ApiReturn<ResultStructure> getLoginComponentUserInfoByH5(@RequestBody GetLoginComponentUserInfoByH5CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getLoginComponentUserInfoByH5CustomizeService.getLoginComponentUserInfoByH5(body.getToken()));
    } 

}
