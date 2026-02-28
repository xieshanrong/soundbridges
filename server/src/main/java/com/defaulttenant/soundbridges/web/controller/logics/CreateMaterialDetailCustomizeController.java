package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CreateMaterialDetailCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateMaterialDetailCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateMaterialDetailCustomizeController {

    @Autowired
    private CreateMaterialDetailCustomizeService createMaterialDetailCustomizeService;

    @PostMapping("/api/lcplogics/createMaterialDetail")
    public ApiReturn<Long> createMaterialDetail(@RequestBody CreateMaterialDetailCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createMaterialDetailCustomizeService.createMaterialDetail(body.getName(), body.getId()));
    } 

}
