package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetExpireTimeByUseridCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetExpireTimeByUseridCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetExpireTimeByUseridCustomizeController {

    @Autowired
    private GetExpireTimeByUseridCustomizeService getExpireTimeByUseridCustomizeService;

    @PostMapping("/api/lcplogics/getExpireTimeByUserid")
    public ApiReturn<Boolean> getExpireTimeByUserid(@RequestBody GetExpireTimeByUseridCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getExpireTimeByUseridCustomizeService.getExpireTimeByUserid(body.getUserId()));
    } 

}
