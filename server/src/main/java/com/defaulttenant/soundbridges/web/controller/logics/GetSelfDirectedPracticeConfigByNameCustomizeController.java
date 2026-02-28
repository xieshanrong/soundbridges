package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.SelfDirectedPracticeConfigEntity; 
import com.defaulttenant.soundbridges.service.logics.GetSelfDirectedPracticeConfigByNameCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetSelfDirectedPracticeConfigByNameCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetSelfDirectedPracticeConfigByNameCustomizeController {

    @Autowired
    private GetSelfDirectedPracticeConfigByNameCustomizeService getSelfDirectedPracticeConfigByNameCustomizeService;

    @PostMapping("/api/lcplogics/getSelfDirectedPracticeConfigByName")
    public ApiReturn<SelfDirectedPracticeConfigEntity> getSelfDirectedPracticeConfigByName(@RequestBody GetSelfDirectedPracticeConfigByNameCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getSelfDirectedPracticeConfigByNameCustomizeService.getSelfDirectedPracticeConfigByName(body.getName()));
    } 

}
