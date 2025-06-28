package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetPracticeByUserIdCustomizeControllerDto; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7758404A978E8009067789E39F1B8AD3; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.service.logics.GetPracticeByUserIdCustomizeService; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetPracticeByUserIdCustomizeController {

    @Autowired
    private GetPracticeByUserIdCustomizeService getPracticeByUserIdCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/practiceAI/0",rules = { })})
    @PostMapping("/api/lcplogics/getPracticeByUserId")
    public ApiReturn<List<AnonymousStructure_7758404A978E8009067789E39F1B8AD3>> getPracticeByUserId(@RequestBody GetPracticeByUserIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getPracticeByUserIdCustomizeService.getPracticeByUserId(body.getUserID()));
    } 

}
