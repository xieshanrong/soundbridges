package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetCateDetailCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetCateDetailCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCateDetailCustomizeController {

    @Autowired
    private GetCateDetailCustomizeService getCateDetailCustomizeService;

    @PostMapping("/api/lcplogics/getCateDetail")
    public ApiReturn<String> getCateDetail(@RequestBody GetCateDetailCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getCateDetailCustomizeService.getCateDetail(body.getId()));
    } 

}
