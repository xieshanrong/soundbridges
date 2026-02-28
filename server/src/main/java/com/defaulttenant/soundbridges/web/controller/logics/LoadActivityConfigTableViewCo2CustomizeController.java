package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0EA8B306DDB619CD924FECB7A29E3A00; 
import com.defaulttenant.soundbridges.service.logics.LoadActivityConfigTableViewCo2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadActivityConfigTableViewCo2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadActivityConfigTableViewCo2CustomizeController {

    @Autowired
    private LoadActivityConfigTableViewCo2CustomizeService loadActivityConfigTableViewCo2CustomizeService;

    @PostMapping("/api/lcplogics/loadActivityConfigTableViewCo2")
    public ApiReturn<AnonymousStructure_0EA8B306DDB619CD924FECB7A29E3A00> loadActivityConfigTableViewCo2(@RequestBody LoadActivityConfigTableViewCo2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadActivityConfigTableViewCo2CustomizeService.loadActivityConfigTableViewCo2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
