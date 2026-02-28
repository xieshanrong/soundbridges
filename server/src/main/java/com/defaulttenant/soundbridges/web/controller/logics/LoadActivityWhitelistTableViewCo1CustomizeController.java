package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D6378388D9F5E1F7657F0F7B8951D84E; 
import com.defaulttenant.soundbridges.service.logics.LoadActivityWhitelistTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadActivityWhitelistTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadActivityWhitelistTableViewCo1CustomizeController {

    @Autowired
    private LoadActivityWhitelistTableViewCo1CustomizeService loadActivityWhitelistTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadActivityWhitelistTableViewCo1")
    public ApiReturn<AnonymousStructure_D6378388D9F5E1F7657F0F7B8951D84E> loadActivityWhitelistTableViewCo1(@RequestBody LoadActivityWhitelistTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadActivityWhitelistTableViewCo1CustomizeService.loadActivityWhitelistTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
