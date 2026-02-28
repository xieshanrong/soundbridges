package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPGetUserNameByUserIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetUserNameByUserIdCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetUserNameByUserIdCustomizeController {

    @Autowired
    private LCAPGetUserNameByUserIdCustomizeService lCAPGetUserNameByUserIdCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetUserNameByUserId")
    public ApiReturn<String> lCAPGetUserNameByUserId(@RequestBody LCAPGetUserNameByUserIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetUserNameByUserIdCustomizeService.lCAPGetUserNameByUserId(body.getUserId()));
    } 

}
