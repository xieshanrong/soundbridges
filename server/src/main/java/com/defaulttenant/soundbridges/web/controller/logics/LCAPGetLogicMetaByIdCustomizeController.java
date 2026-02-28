package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.LCAPLogicMeta; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetLogicMetaByIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetLogicMetaByIdCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetLogicMetaByIdCustomizeController {

    @Autowired
    private LCAPGetLogicMetaByIdCustomizeService lCAPGetLogicMetaByIdCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetLogicMetaById")
    public ApiReturn<LCAPLogicMeta> lCAPGetLogicMetaById(@RequestBody LCAPGetLogicMetaByIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetLogicMetaByIdCustomizeService.lCAPGetLogicMetaById(body.getId()));
    } 

}
