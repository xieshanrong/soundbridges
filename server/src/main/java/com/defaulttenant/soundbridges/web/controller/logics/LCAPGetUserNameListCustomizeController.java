package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPGetUserNameListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetUserNameListCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetUserNameListCustomizeController {

    @Autowired
    private LCAPGetUserNameListCustomizeService lCAPGetUserNameListCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetUserNameList")
    public ApiReturn<List<String>> lCAPGetUserNameList(@RequestBody LCAPGetUserNameListCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetUserNameListCustomizeService.lCAPGetUserNameList(body.getUserName()));
    } 

}
