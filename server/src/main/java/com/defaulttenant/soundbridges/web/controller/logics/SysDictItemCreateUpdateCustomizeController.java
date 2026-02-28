package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.SysDictItemCreateUpdateCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.SysDictItemCreateUpdateCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class SysDictItemCreateUpdateCustomizeController {

    @Autowired
    private SysDictItemCreateUpdateCustomizeService sysDictItemCreateUpdateCustomizeService;

    @PostMapping("/api/lcplogics/sysDictItemCreateUpdate")
    public ApiReturn<Map<String, String>> sysDictItemCreateUpdate(@RequestBody SysDictItemCreateUpdateCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(sysDictItemCreateUpdateCustomizeService.sysDictItemCreateUpdate(body.getSysDictItem()));
    } 

}
