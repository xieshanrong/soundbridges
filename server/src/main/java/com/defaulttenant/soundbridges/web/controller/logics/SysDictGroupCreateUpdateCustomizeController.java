package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.SysDictGroupCreateUpdateCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.SysDictGroupCreateUpdateCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class SysDictGroupCreateUpdateCustomizeController {

    @Autowired
    private SysDictGroupCreateUpdateCustomizeService sysDictGroupCreateUpdateCustomizeService;

    @PostMapping("/api/lcplogics/sysDictGroupCreateUpdate")
    public ApiReturn<Map<String, String>> sysDictGroupCreateUpdate(@RequestBody SysDictGroupCreateUpdateCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(sysDictGroupCreateUpdateCustomizeService.sysDictGroupCreateUpdate(body.getSysDictGroup()));
    } 

}
