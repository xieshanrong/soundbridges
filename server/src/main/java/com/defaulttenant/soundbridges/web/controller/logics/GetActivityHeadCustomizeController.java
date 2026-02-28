package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C404F49F8281E11E72D3BF7D486A2886; 
import com.defaulttenant.soundbridges.service.logics.GetActivityHeadCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetActivityHeadCustomizeController {

    @Autowired
    private GetActivityHeadCustomizeService getActivityHeadCustomizeService;

    @PostMapping("/api/lcplogics/getActivityHead")
    public ApiReturn<AnonymousStructure_C404F49F8281E11E72D3BF7D486A2886> getActivityHead() throws Exception {
        return ApiReturn.of(getActivityHeadCustomizeService.getActivityHead());
    } 

}
