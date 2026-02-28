package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F415A91C313274E66CD7DC26C87A35C3; 
import com.defaulttenant.soundbridges.service.logics.LoadRegistrationTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadRegistrationTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadRegistrationTableViewCo1CustomizeController {

    @Autowired
    private LoadRegistrationTableViewCo1CustomizeService loadRegistrationTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadRegistrationTableViewCo1")
    public ApiReturn<AnonymousStructure_F415A91C313274E66CD7DC26C87A35C3> loadRegistrationTableViewCo1(@RequestBody LoadRegistrationTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadRegistrationTableViewCo1CustomizeService.loadRegistrationTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
