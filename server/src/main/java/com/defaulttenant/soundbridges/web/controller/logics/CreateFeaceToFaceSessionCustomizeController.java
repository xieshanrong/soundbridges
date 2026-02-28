package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.FaceToFaceSessionEntity; 
import com.defaulttenant.soundbridges.service.logics.CreateFeaceToFaceSessionCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateFeaceToFaceSessionCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateFeaceToFaceSessionCustomizeController {

    @Autowired
    private CreateFeaceToFaceSessionCustomizeService createFeaceToFaceSessionCustomizeService;

    @PostMapping("/api/lcplogics/createFeaceToFaceSession")
    public ApiReturn<FaceToFaceSessionEntity> createFeaceToFaceSession(@RequestBody CreateFeaceToFaceSessionCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createFeaceToFaceSessionCustomizeService.createFeaceToFaceSession(body.getParam1()));
    } 

}
