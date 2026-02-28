package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.LCAPLoginResponseStructure; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoginNormalCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoginNormalCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPLoginNormalCustomizeController {

    @Autowired
    private LCAPLoginNormalCustomizeService lCAPLoginNormalCustomizeService;

    @PostMapping("/api/lcplogics/LCAPLoginNormal")
    public ApiReturn<LCAPLoginResponseStructure> lCAPLoginNormal(@RequestBody LCAPLoginNormalCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoginNormalCustomizeService.lCAPLoginNormal(body.getUserName(), body.getPassWord()));
    } 

}
