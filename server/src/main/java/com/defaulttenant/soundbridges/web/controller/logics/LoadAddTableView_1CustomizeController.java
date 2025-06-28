package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.LoadAddTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadAddTableView_1CustomizeControllerDto; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LoadAddTableView_1CustomizeController {

    @Autowired
    private LoadAddTableView_1CustomizeService loadAddTableView_1CustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/dashboard/addCate/0",rules = { })})
    @PostMapping("/api/lcplogics/loadAddTableView_1")
    public ApiReturn<AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8> loadAddTableView_1(@RequestBody LoadAddTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadAddTableView_1CustomizeService.loadAddTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
