package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetUpdateQrCodeShareCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetUpdateQrCodeShareCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetUpdateQrCodeShareCustomizeController {

    @Autowired
    private GetUpdateQrCodeShareCustomizeService getUpdateQrCodeShareCustomizeService;

    @PostMapping("/api/lcplogics/getUpdateQrCodeShare")
    public void getUpdateQrCodeShare(@RequestBody GetUpdateQrCodeShareCustomizeControllerDto body) throws Exception {
        getUpdateQrCodeShareCustomizeService.getUpdateQrCodeShare(body.getUuid(), body.getSessionId(), body.getUpdateType());
    } 

}
