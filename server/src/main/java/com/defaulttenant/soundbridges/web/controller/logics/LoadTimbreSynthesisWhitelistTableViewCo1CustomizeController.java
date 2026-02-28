package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F451F9235E3A7DA2F9E2332E46941E68; 
import com.defaulttenant.soundbridges.service.logics.LoadTimbreSynthesisWhitelistTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadTimbreSynthesisWhitelistTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadTimbreSynthesisWhitelistTableViewCo1CustomizeController {

    @Autowired
    private LoadTimbreSynthesisWhitelistTableViewCo1CustomizeService loadTimbreSynthesisWhitelistTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadTimbreSynthesisWhitelistTableViewCo1")
    public ApiReturn<AnonymousStructure_F451F9235E3A7DA2F9E2332E46941E68> loadTimbreSynthesisWhitelistTableViewCo1(@RequestBody LoadTimbreSynthesisWhitelistTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadTimbreSynthesisWhitelistTableViewCo1CustomizeService.loadTimbreSynthesisWhitelistTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
