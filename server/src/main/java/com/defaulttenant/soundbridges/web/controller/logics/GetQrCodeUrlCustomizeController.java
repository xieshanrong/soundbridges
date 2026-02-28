package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.InterfaceDataStructure; 
import com.defaulttenant.soundbridges.service.logics.GetQrCodeUrlCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetQrCodeUrlCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetQrCodeUrlCustomizeController {

    @Autowired
    private GetQrCodeUrlCustomizeService getQrCodeUrlCustomizeService;

    @PostMapping("/api/lcplogics/getQrCodeUrl")
    public ApiReturn<InterfaceDataStructure> getQrCodeUrl(@RequestBody GetQrCodeUrlCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getQrCodeUrlCustomizeService.getQrCodeUrl(body.getUuid(), body.getSessionId(), body.getQueryId()));
    } 

}
