package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.UpdateMaterialDetailCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.UpdateMaterialDetailCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class UpdateMaterialDetailCustomizeController {

    @Autowired
    private UpdateMaterialDetailCustomizeService updateMaterialDetailCustomizeService;

    @PostMapping("/api/lcplogics/updateMaterialDetail")
    public ApiReturn<Long> updateMaterialDetail(@RequestBody UpdateMaterialDetailCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(updateMaterialDetailCustomizeService.updateMaterialDetail(body.getName(), body.getId()));
    } 

}
