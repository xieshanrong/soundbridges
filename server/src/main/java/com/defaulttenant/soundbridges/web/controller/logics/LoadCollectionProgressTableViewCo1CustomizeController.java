package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1F7788C610750C29AB573B4B3FBBD0D4; 
import com.defaulttenant.soundbridges.service.logics.LoadCollectionProgressTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadCollectionProgressTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadCollectionProgressTableViewCo1CustomizeController {

    @Autowired
    private LoadCollectionProgressTableViewCo1CustomizeService loadCollectionProgressTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadCollectionProgressTableViewCo1")
    public ApiReturn<AnonymousStructure_1F7788C610750C29AB573B4B3FBBD0D4> loadCollectionProgressTableViewCo1(@RequestBody LoadCollectionProgressTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadCollectionProgressTableViewCo1CustomizeService.loadCollectionProgressTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
