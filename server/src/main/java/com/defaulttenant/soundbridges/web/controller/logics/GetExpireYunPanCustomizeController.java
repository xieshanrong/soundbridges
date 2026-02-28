package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetExpireYunPanCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetExpireYunPanCustomizeController {

    @Autowired
    private GetExpireYunPanCustomizeService getExpireYunPanCustomizeService;

    @PostMapping("/api/lcplogics/getExpireYunPan")
    public ApiReturn<String> getExpireYunPan() throws Exception {
        return ApiReturn.of(getExpireYunPanCustomizeService.getExpireYunPan());
    } 

}
