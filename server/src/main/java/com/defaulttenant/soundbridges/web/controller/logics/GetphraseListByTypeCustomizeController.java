package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421; 
import java.util.List; 
import com.defaulttenant.soundbridges.service.logics.GetphraseListByTypeCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetphraseListByTypeCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetphraseListByTypeCustomizeController {

    @Autowired
    private GetphraseListByTypeCustomizeService getphraseListByTypeCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/phraseTraining/3",rules = { }),@ValidationRuleGroup(value = "/m/index/phraseTraining/5",rules = { }),@ValidationRuleGroup(value = "/m/index/phraseTraining/1",rules = { }),@ValidationRuleGroup(value = "/m/index/phraseTraining/0",rules = { }),@ValidationRuleGroup(value = "/m/index/phraseTraining/4",rules = { }),@ValidationRuleGroup(value = "/m/index/phraseTraining/2",rules = { }),@ValidationRuleGroup(value = "/m/index/phraseTrainingDetail/0",rules = { })})
    @PostMapping("/api/lcplogics/getphraseListByType")
    public ApiReturn<List<AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421>> getphraseListByType(@RequestBody GetphraseListByTypeCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getphraseListByTypeCustomizeService.getphraseListByType(body.getType()));
    } 

}
