package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AC74223620DB7B336565C62D383911BB; 
import com.defaulttenant.soundbridges.service.logics.GetSelfDirectedPracticeConfigByName1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetSelfDirectedPracticeConfigByName1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetSelfDirectedPracticeConfigByName1CustomizeController {

    @Autowired
    private GetSelfDirectedPracticeConfigByName1CustomizeService getSelfDirectedPracticeConfigByName1CustomizeService;

    @PostMapping("/api/lcplogics/getSelfDirectedPracticeConfigByName1")
    public ApiReturn<AnonymousStructure_AC74223620DB7B336565C62D383911BB> getSelfDirectedPracticeConfigByName1(@RequestBody GetSelfDirectedPracticeConfigByName1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getSelfDirectedPracticeConfigByName1CustomizeService.getSelfDirectedPracticeConfigByName1(body.getName()));
    } 

}
