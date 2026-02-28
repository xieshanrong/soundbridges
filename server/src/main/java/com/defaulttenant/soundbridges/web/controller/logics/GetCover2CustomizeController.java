package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetCover2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetCover2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCover2CustomizeController {

    @Autowired
    private GetCover2CustomizeService getCover2CustomizeService;

    @PostMapping("/api/lcplogics/getCover2")
    public ApiReturn<String> getCover2(@RequestBody GetCover2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getCover2CustomizeService.getCover2(body.getId()));
    } 

}
