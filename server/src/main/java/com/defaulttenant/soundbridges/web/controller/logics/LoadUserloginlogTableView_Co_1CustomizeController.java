package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2ACC97A0504B19B9C5EC7D0C487EDC9B; 
import com.defaulttenant.soundbridges.service.logics.LoadUserloginlogTableView_Co_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadUserloginlogTableView_Co_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadUserloginlogTableView_Co_1CustomizeController {

    @Autowired
    private LoadUserloginlogTableView_Co_1CustomizeService loadUserloginlogTableView_Co_1CustomizeService;

    @PostMapping("/api/lcplogics/loadUserloginlogTableView_Co_1")
    public ApiReturn<AnonymousStructure_2ACC97A0504B19B9C5EC7D0C487EDC9B> loadUserloginlogTableView_Co_1(@RequestBody LoadUserloginlogTableView_Co_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadUserloginlogTableView_Co_1CustomizeService.loadUserloginlogTableView_Co_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getStatime(), body.getEndtime()));
    } 

}
