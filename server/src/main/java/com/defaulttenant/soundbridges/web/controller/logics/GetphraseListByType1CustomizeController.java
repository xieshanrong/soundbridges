package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetphraseListByType1CustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.service.logics.GetphraseListByType1CustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetphraseListByType1CustomizeController {

    @Autowired
    private GetphraseListByType1CustomizeService getphraseListByType1CustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/tabList/self_directedPractice/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/self_directedPractice/1",rules = { })})
    @PostMapping("/api/lcplogics/getphraseListByType1")
    public ApiReturn<List<AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421>> getphraseListByType1(@RequestBody GetphraseListByType1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getphraseListByType1CustomizeService.getphraseListByType1(body.getType()));
    } 

}
