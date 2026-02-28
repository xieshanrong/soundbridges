package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.DelUserInfoBpExpireTimeCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DelUserInfoBpExpireTimeCustomizeController {

    @Autowired
    private DelUserInfoBpExpireTimeCustomizeService delUserInfoBpExpireTimeCustomizeService;

    @PostMapping("/api/lcplogics/delUserInfoBpExpireTime")
    public void delUserInfoBpExpireTime() throws Exception {
        delUserInfoBpExpireTimeCustomizeService.delUserInfoBpExpireTime();
    } 

}
