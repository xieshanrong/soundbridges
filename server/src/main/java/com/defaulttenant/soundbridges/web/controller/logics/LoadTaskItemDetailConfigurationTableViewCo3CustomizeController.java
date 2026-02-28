package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D59B8347B77B181599B45DD94E17F5F0; 
import com.defaulttenant.soundbridges.service.logics.LoadTaskItemDetailConfigurationTableViewCo3CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadTaskItemDetailConfigurationTableViewCo3CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadTaskItemDetailConfigurationTableViewCo3CustomizeController {

    @Autowired
    private LoadTaskItemDetailConfigurationTableViewCo3CustomizeService loadTaskItemDetailConfigurationTableViewCo3CustomizeService;

    @PostMapping("/api/lcplogics/loadTaskItemDetailConfigurationTableViewCo3")
    public ApiReturn<AnonymousStructure_D59B8347B77B181599B45DD94E17F5F0> loadTaskItemDetailConfigurationTableViewCo3(@RequestBody LoadTaskItemDetailConfigurationTableViewCo3CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadTaskItemDetailConfigurationTableViewCo3CustomizeService.loadTaskItemDetailConfigurationTableViewCo3(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
