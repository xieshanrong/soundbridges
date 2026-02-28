package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_229BBBAF8D02D359C8478E7416ACCEA4; 
import com.defaulttenant.soundbridges.service.logics.LoadFunctionIdConfigPageTableViewCo2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadFunctionIdConfigPageTableViewCo2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadFunctionIdConfigPageTableViewCo2CustomizeController {

    @Autowired
    private LoadFunctionIdConfigPageTableViewCo2CustomizeService loadFunctionIdConfigPageTableViewCo2CustomizeService;

    @PostMapping("/api/lcplogics/loadFunctionIdConfigPageTableViewCo2")
    public ApiReturn<AnonymousStructure_229BBBAF8D02D359C8478E7416ACCEA4> loadFunctionIdConfigPageTableViewCo2(@RequestBody LoadFunctionIdConfigPageTableViewCo2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadFunctionIdConfigPageTableViewCo2CustomizeService.loadFunctionIdConfigPageTableViewCo2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getCreatedStartTime(), body.getCreatedEndTime(), body.getUpdatedStartTime(), body.getUpdatedEndTime()));
    } 

}
