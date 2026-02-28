package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPUpdateNormalUserCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPUpdateNormalUserCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPUpdateNormalUserCustomizeController {

    @Autowired
    private LCAPUpdateNormalUserCustomizeService lCAPUpdateNormalUserCustomizeService;

    @PostMapping("/api/lcplogics/LCAPUpdateNormalUser")
    public ApiReturn<Boolean> lCAPUpdateNormalUser(@RequestBody LCAPUpdateNormalUserCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPUpdateNormalUserCustomizeService.lCAPUpdateNormalUser(body.getUser(), body.getIsUpdate()));
    } 

}
