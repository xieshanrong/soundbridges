package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.UpdateMaterialCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.UpdateMaterialCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class UpdateMaterialCustomizeController {

    @Autowired
    private UpdateMaterialCustomizeService updateMaterialCustomizeService;

    @PostMapping("/api/lcplogics/updateMaterial")
    public void updateMaterial(@RequestBody UpdateMaterialCustomizeControllerDto body) throws Exception {
        updateMaterialCustomizeService.updateMaterial(body.getMaterialBoolean(), body.getMaterialUrl());
    } 

}
