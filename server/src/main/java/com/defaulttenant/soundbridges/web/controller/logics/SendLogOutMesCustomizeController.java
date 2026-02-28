package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.service.logics.SendLogOutMesCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class SendLogOutMesCustomizeController {

    @Autowired
    private SendLogOutMesCustomizeService sendLogOutMesCustomizeService;

    @PostMapping("/api/lcplogics/sendLogOutMes")
    public ApiReturn<StandardReturnStructure> sendLogOutMes() throws Exception {
        return ApiReturn.of(sendLogOutMesCustomizeService.sendLogOutMes());
    } 

}
