package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.service.logics.GetCateListCustomizeService; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD; 

@RestController
public class GetCateListCustomizeController {

    @Autowired
    private GetCateListCustomizeService getCateListCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/textdetail/0",rules = { }),@ValidationRuleGroup(value = "/m/index/cateAll/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/textIndex/0",rules = { }),@ValidationRuleGroup(value = "/m/index/videoShow/0",rules = { })})
    @PostMapping("/api/lcplogics/getCateList")
    public ApiReturn<List<AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD>> getCateList() throws Exception {
        return ApiReturn.of(getCateListCustomizeService.getCateList());
    } 

}
