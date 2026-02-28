package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.DelUserInfoCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DelUserInfoCustomizeController {

    @Autowired
    private DelUserInfoCustomizeService delUserInfoCustomizeService;

    @PostMapping("/api/lcplogics/delUserInfo")
    public void delUserInfo() throws Exception {
        delUserInfoCustomizeService.delUserInfo();
    } 

}
