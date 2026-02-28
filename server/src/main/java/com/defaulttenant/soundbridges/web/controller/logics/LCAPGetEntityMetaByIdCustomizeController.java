package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.LCAPEntityMeta; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetEntityMetaByIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetEntityMetaByIdCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetEntityMetaByIdCustomizeController {

    @Autowired
    private LCAPGetEntityMetaByIdCustomizeService lCAPGetEntityMetaByIdCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetEntityMetaById")
    public ApiReturn<LCAPEntityMeta> lCAPGetEntityMetaById(@RequestBody LCAPGetEntityMetaByIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetEntityMetaByIdCustomizeService.lCAPGetEntityMetaById(body.getId()));
    } 

}
