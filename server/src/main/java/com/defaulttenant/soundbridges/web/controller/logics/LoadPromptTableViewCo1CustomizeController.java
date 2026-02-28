package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8FCC06F8D48293683F65147AB7BA31F4; 
import com.defaulttenant.soundbridges.service.logics.LoadPromptTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadPromptTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadPromptTableViewCo1CustomizeController {

    @Autowired
    private LoadPromptTableViewCo1CustomizeService loadPromptTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadPromptTableViewCo1")
    public ApiReturn<AnonymousStructure_8FCC06F8D48293683F65147AB7BA31F4> loadPromptTableViewCo1(@RequestBody LoadPromptTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadPromptTableViewCo1CustomizeService.loadPromptTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
