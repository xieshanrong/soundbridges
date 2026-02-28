package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5718DCEDF97D75F62E4C05B695757BF7; 
import com.defaulttenant.soundbridges.service.logics.LoadFeedBackPageTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadFeedBackPageTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadFeedBackPageTableViewCo1CustomizeController {

    @Autowired
    private LoadFeedBackPageTableViewCo1CustomizeService loadFeedBackPageTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadFeedBackPageTableViewCo1")
    public ApiReturn<AnonymousStructure_5718DCEDF97D75F62E4C05B695757BF7> loadFeedBackPageTableViewCo1(@RequestBody LoadFeedBackPageTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadFeedBackPageTableViewCo1CustomizeService.loadFeedBackPageTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
