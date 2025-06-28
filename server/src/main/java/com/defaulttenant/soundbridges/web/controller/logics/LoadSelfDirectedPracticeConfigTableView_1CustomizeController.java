package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.LoadSelfDirectedPracticeConfigTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B0D886A84044E6C452D87B1EA269B3E1; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadSelfDirectedPracticeConfigTableView_1CustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LoadSelfDirectedPracticeConfigTableView_1CustomizeController {

    @Autowired
    private LoadSelfDirectedPracticeConfigTableView_1CustomizeService loadSelfDirectedPracticeConfigTableView_1CustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/dashboard/SelfDirectedPracticeConfig/0",rules = { })})
    @PostMapping("/api/lcplogics/loadSelfDirectedPracticeConfigTableView_1")
    public ApiReturn<AnonymousStructure_B0D886A84044E6C452D87B1EA269B3E1> loadSelfDirectedPracticeConfigTableView_1(@RequestBody LoadSelfDirectedPracticeConfigTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadSelfDirectedPracticeConfigTableView_1CustomizeService.loadSelfDirectedPracticeConfigTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
