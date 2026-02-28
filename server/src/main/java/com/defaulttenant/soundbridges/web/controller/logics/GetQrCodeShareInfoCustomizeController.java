package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetQrCodeShareInfoCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetQrCodeShareInfoCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetQrCodeShareInfoCustomizeController {

    @Autowired
    private GetQrCodeShareInfoCustomizeService getQrCodeShareInfoCustomizeService;

    @PostMapping("/api/lcplogics/getQrCodeShareInfo")
    public ApiReturn<Boolean> getQrCodeShareInfo(@RequestBody GetQrCodeShareInfoCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getQrCodeShareInfoCustomizeService.getQrCodeShareInfo(body.getUuid(), body.getSessionId()));
    } 

}
