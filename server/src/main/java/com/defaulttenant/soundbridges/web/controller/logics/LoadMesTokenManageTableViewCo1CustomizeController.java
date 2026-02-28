package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A7FBDA2847D4897F4E7A0ED9C49FFA76; 
import com.defaulttenant.soundbridges.service.logics.LoadMesTokenManageTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadMesTokenManageTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadMesTokenManageTableViewCo1CustomizeController {

    @Autowired
    private LoadMesTokenManageTableViewCo1CustomizeService loadMesTokenManageTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadMesTokenManageTableViewCo1")
    public ApiReturn<AnonymousStructure_A7FBDA2847D4897F4E7A0ED9C49FFA76> loadMesTokenManageTableViewCo1(@RequestBody LoadMesTokenManageTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadMesTokenManageTableViewCo1CustomizeService.loadMesTokenManageTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
