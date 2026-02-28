package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.MesTokenRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.MesTokenVoStructure; 
import com.defaulttenant.soundbridges.service.logics.GetMesTokenCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetMesTokenController {

    @Autowired
    private GetMesTokenCustomizeService getMesTokenCustomizeService;

    @PostMapping("/rest/getMesToken")
    public MesTokenRspStructure getMesToken(@RequestBody MesTokenVoStructure vo) throws Exception {
        return getMesTokenCustomizeService.getMesToken(vo);
    } 

}
