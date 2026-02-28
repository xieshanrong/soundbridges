package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.PhoneExistWhiteListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.PhoneExistWhiteListCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class PhoneExistWhiteListCustomizeController {

    @Autowired
    private PhoneExistWhiteListCustomizeService phoneExistWhiteListCustomizeService;

    @PostMapping("/api/lcplogics/phoneExistWhiteList")
    public ApiReturn<Boolean> phoneExistWhiteList(@RequestBody PhoneExistWhiteListCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(phoneExistWhiteListCustomizeService.phoneExistWhiteList(body.getId(), body.getPhone()));
    } 

}
