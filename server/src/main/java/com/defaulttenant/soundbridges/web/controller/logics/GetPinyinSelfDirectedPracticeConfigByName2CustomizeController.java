package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F7E51AC186A3E5291EAAD6CD2BDD8732; 
import com.defaulttenant.soundbridges.service.logics.GetPinyinSelfDirectedPracticeConfigByName2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetPinyinSelfDirectedPracticeConfigByName2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetPinyinSelfDirectedPracticeConfigByName2CustomizeController {

    @Autowired
    private GetPinyinSelfDirectedPracticeConfigByName2CustomizeService getPinyinSelfDirectedPracticeConfigByName2CustomizeService;

    @PostMapping("/api/lcplogics/getPinyinSelfDirectedPracticeConfigByName2")
    public ApiReturn<AnonymousStructure_F7E51AC186A3E5291EAAD6CD2BDD8732> getPinyinSelfDirectedPracticeConfigByName2(@RequestBody GetPinyinSelfDirectedPracticeConfigByName2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getPinyinSelfDirectedPracticeConfigByName2CustomizeService.getPinyinSelfDirectedPracticeConfigByName2(body.getName()));
    } 

}
