package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetBrInfoByUserIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetBrInfoByUserIdCustomizeController {

    @Autowired
    private GetBrInfoByUserIdCustomizeService getBrInfoByUserIdCustomizeService;

    @PostMapping("/api/lcplogics/getBrInfoByUserId")
    public ApiReturn<Boolean> getBrInfoByUserId() throws Exception {
        return ApiReturn.of(getBrInfoByUserIdCustomizeService.getBrInfoByUserId());
    } 

}
