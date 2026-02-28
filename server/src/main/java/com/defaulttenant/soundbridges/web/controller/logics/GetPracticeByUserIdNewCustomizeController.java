package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_BC42584C072ACDD433CD8CC4DEAA285D; 
import com.defaulttenant.soundbridges.service.logics.GetPracticeByUserIdNewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetPracticeByUserIdNewCustomizeController {

    @Autowired
    private GetPracticeByUserIdNewCustomizeService getPracticeByUserIdNewCustomizeService;

    @PostMapping("/api/lcplogics/getPracticeByUserIdNew")
    public ApiReturn<List<AnonymousStructure_BC42584C072ACDD433CD8CC4DEAA285D>> getPracticeByUserIdNew() throws Exception {
        return ApiReturn.of(getPracticeByUserIdNewCustomizeService.getPracticeByUserIdNew());
    } 

}
