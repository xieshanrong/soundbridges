package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0D481784FCAEE61959C070C0762DA0DA; 
import com.defaulttenant.soundbridges.service.logics.LoadAddTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadAddTableView_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadAddTableView_1CustomizeController {

    @Autowired
    private LoadAddTableView_1CustomizeService loadAddTableView_1CustomizeService;

    @PostMapping("/api/lcplogics/loadAddTableView_1")
    public ApiReturn<AnonymousStructure_0D481784FCAEE61959C070C0762DA0DA> loadAddTableView_1(@RequestBody LoadAddTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadAddTableView_1CustomizeService.loadAddTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
