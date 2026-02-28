package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.DowloadResultStructure; 
import com.defaulttenant.soundbridges.service.logics.DownAllCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.DownAllCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DownAllCustomizeController {

    @Autowired
    private DownAllCustomizeService downAllCustomizeService;

    @PostMapping("/api/lcplogics/downAll")
    public ApiReturn<DowloadResultStructure> downAll(@RequestBody DownAllCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(downAllCustomizeService.downAll(body.getPhone(), body.getStartTime(), body.getEndTime()));
    } 

}
