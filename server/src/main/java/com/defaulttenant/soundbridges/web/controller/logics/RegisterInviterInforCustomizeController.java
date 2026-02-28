package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.RegisterInviterInforCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.RegisterInviterInforCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class RegisterInviterInforCustomizeController {

    @Autowired
    private RegisterInviterInforCustomizeService registerInviterInforCustomizeService;

    @PostMapping("/api/lcplogics/registerInviterInfor")
    public ApiReturn<Map<String, String>> registerInviterInfor(@RequestBody RegisterInviterInforCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(registerInviterInforCustomizeService.registerInviterInfor(body.getUserId(), body.getCode(), body.getInviterUserId()));
    } 

}
