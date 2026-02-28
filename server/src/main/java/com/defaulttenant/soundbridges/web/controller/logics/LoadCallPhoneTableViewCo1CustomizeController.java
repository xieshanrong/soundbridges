package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8FACB83882A3FF2354996B4F1D026343; 
import com.defaulttenant.soundbridges.service.logics.LoadCallPhoneTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadCallPhoneTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadCallPhoneTableViewCo1CustomizeController {

    @Autowired
    private LoadCallPhoneTableViewCo1CustomizeService loadCallPhoneTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadCallPhoneTableViewCo1")
    public ApiReturn<AnonymousStructure_8FACB83882A3FF2354996B4F1D026343> loadCallPhoneTableViewCo1(@RequestBody LoadCallPhoneTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadCallPhoneTableViewCo1CustomizeService.loadCallPhoneTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
