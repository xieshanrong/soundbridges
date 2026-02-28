package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.MesTokenRspStructure; 
import com.defaulttenant.soundbridges.service.logics.GetMesTokenCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetMesTokenCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetMesTokenCustomizeController {

    @Autowired
    private GetMesTokenCustomizeService getMesTokenCustomizeService;

    @PostMapping("/api/lcplogics/getMesToken")
    public ApiReturn<MesTokenRspStructure> getMesToken(@RequestBody GetMesTokenCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getMesTokenCustomizeService.getMesToken(body.getVo()));
    } 

}
