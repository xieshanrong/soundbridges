package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.DelUserBpExpireTimeCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DelUserBpExpireTimeCustomizeController {

    @Autowired
    private DelUserBpExpireTimeCustomizeService delUserBpExpireTimeCustomizeService;

    @PostMapping("/api/lcplogics/delUserBpExpireTime")
    public void delUserBpExpireTime() throws Exception {
        delUserBpExpireTimeCustomizeService.delUserBpExpireTime();
    } 

}
