package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetBrInfoByUserIdNewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetBrInfoByUserIdNewCustomizeController {

    @Autowired
    private GetBrInfoByUserIdNewCustomizeService getBrInfoByUserIdNewCustomizeService;

    @PostMapping("/api/lcplogics/getBrInfoByUserIdNew")
    public ApiReturn<Boolean> getBrInfoByUserIdNew() throws Exception {
        return ApiReturn.of(getBrInfoByUserIdNewCustomizeService.getBrInfoByUserIdNew());
    } 

}
