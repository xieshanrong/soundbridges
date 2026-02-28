package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_77E5BF03CF062C986222B812C7895F06; 
import com.defaulttenant.soundbridges.service.logics.GetTaskThreeStatusCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetTaskThreeStatusCustomizeController {

    @Autowired
    private GetTaskThreeStatusCustomizeService getTaskThreeStatusCustomizeService;

    @PostMapping("/api/lcplogics/getTaskThreeStatus")
    public ApiReturn<AnonymousStructure_77E5BF03CF062C986222B812C7895F06> getTaskThreeStatus() throws Exception {
        return ApiReturn.of(getTaskThreeStatusCustomizeService.getTaskThreeStatus());
    } 

}
