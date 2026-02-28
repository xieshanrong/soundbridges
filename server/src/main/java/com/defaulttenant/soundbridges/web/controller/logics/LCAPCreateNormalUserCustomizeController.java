package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPCreateNormalUserCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPCreateNormalUserCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPCreateNormalUserCustomizeController {

    @Autowired
    private LCAPCreateNormalUserCustomizeService lCAPCreateNormalUserCustomizeService;

    @PostMapping("/api/lcplogics/LCAPCreateNormalUser")
    public ApiReturn<Boolean> lCAPCreateNormalUser(@RequestBody LCAPCreateNormalUserCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPCreateNormalUserCustomizeService.lCAPCreateNormalUser(body.getUser()));
    } 

}
