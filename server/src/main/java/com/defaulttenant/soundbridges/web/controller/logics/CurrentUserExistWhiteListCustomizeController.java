package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CurrentUserExistWhiteListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CurrentUserExistWhiteListCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CurrentUserExistWhiteListCustomizeController {

    @Autowired
    private CurrentUserExistWhiteListCustomizeService currentUserExistWhiteListCustomizeService;

    @PostMapping("/api/lcplogics/currentUserExistWhiteList")
    public ApiReturn<Boolean> currentUserExistWhiteList(@RequestBody CurrentUserExistWhiteListCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(currentUserExistWhiteListCustomizeService.currentUserExistWhiteList(body.getPhone()));
    } 

}
