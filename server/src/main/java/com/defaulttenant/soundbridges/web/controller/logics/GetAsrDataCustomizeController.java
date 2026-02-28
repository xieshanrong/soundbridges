package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.AsrMultiModelDataEntity; 
import com.defaulttenant.soundbridges.service.logics.GetAsrDataCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetAsrDataCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetAsrDataCustomizeController {

    @Autowired
    private GetAsrDataCustomizeService getAsrDataCustomizeService;

    @PostMapping("/api/lcplogics/getAsrData")
    public ApiReturn<AsrMultiModelDataEntity> getAsrData(@RequestBody GetAsrDataCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getAsrDataCustomizeService.getAsrData(body.getUuid()));
    } 

}
