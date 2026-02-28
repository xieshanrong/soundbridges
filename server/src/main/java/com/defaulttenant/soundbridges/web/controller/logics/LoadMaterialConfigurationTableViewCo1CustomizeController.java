package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_765D27381F82AFFB78286B42E3081293; 
import com.defaulttenant.soundbridges.service.logics.LoadMaterialConfigurationTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadMaterialConfigurationTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadMaterialConfigurationTableViewCo1CustomizeController {

    @Autowired
    private LoadMaterialConfigurationTableViewCo1CustomizeService loadMaterialConfigurationTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadMaterialConfigurationTableViewCo1")
    public ApiReturn<AnonymousStructure_765D27381F82AFFB78286B42E3081293> loadMaterialConfigurationTableViewCo1(@RequestBody LoadMaterialConfigurationTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadMaterialConfigurationTableViewCo1CustomizeService.loadMaterialConfigurationTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
