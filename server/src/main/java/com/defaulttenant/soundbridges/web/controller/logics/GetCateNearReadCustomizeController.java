package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetCateNearReadCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetCateNearReadCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCateNearReadCustomizeController {

    @Autowired
    private GetCateNearReadCustomizeService getCateNearReadCustomizeService;

    @PostMapping("/api/lcplogics/getCateNearRead")
    public ApiReturn<Long> getCateNearRead(@RequestBody GetCateNearReadCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getCateNearReadCustomizeService.getCateNearRead(body.getCId()));
    } 

}
