package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1D0DC2D907E92A21BCAF55F916435398; 
import com.defaulttenant.soundbridges.service.logics.LoadTaskItemConfigurationTableViewCo3CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadTaskItemConfigurationTableViewCo3CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadTaskItemConfigurationTableViewCo3CustomizeController {

    @Autowired
    private LoadTaskItemConfigurationTableViewCo3CustomizeService loadTaskItemConfigurationTableViewCo3CustomizeService;

    @PostMapping("/api/lcplogics/loadTaskItemConfigurationTableViewCo3")
    public ApiReturn<AnonymousStructure_1D0DC2D907E92A21BCAF55F916435398> loadTaskItemConfigurationTableViewCo3(@RequestBody LoadTaskItemConfigurationTableViewCo3CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadTaskItemConfigurationTableViewCo3CustomizeService.loadTaskItemConfigurationTableViewCo3(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
