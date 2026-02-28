package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetUserByUserIdsCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetUserByUserIdsCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetUserByUserIdsCustomizeController {

    @Autowired
    private LCAPGetUserByUserIdsCustomizeService lCAPGetUserByUserIdsCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetUserByUserIds")
    public ApiReturn<List<LCAPUser>> lCAPGetUserByUserIds(@RequestBody LCAPGetUserByUserIdsCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetUserByUserIdsCustomizeService.lCAPGetUserByUserIds(body.getUserIds()));
    } 

}
