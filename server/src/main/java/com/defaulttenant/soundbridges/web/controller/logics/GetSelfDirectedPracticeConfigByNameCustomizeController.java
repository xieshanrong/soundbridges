package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.GetSelfDirectedPracticeConfigByNameCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.domain.entities.SelfDirectedPracticeConfigEntity; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetSelfDirectedPracticeConfigByNameCustomizeControllerDto; 

@RestController
public class GetSelfDirectedPracticeConfigByNameCustomizeController {

    @Autowired
    private GetSelfDirectedPracticeConfigByNameCustomizeService getSelfDirectedPracticeConfigByNameCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/self_directedPracticeDetail/0",rules = { }),@ValidationRuleGroup(value = "/m/index/PinyinTraining_MotherTable/0",rules = { }),@ValidationRuleGroup(value = "/m/index/phraseTrainingDetail/0",rules = { }),@ValidationRuleGroup(value = "/m/index/PinyinTraining_InitialConsonantTable/0",rules = { })})
    @PostMapping("/api/lcplogics/getSelfDirectedPracticeConfigByName")
    public ApiReturn<SelfDirectedPracticeConfigEntity> getSelfDirectedPracticeConfigByName(@RequestBody GetSelfDirectedPracticeConfigByNameCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getSelfDirectedPracticeConfigByNameCustomizeService.getSelfDirectedPracticeConfigByName(body.getName()));
    } 

}
