package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.SelfDirectedPracticeConfigEntity; 
import com.defaulttenant.soundbridges.service.logics.GetSelfDirectedPracticeConfigByTitleCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetSelfDirectedPracticeConfigByTitleCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetSelfDirectedPracticeConfigByTitleCustomizeController {

    @Autowired
    private GetSelfDirectedPracticeConfigByTitleCustomizeService getSelfDirectedPracticeConfigByTitleCustomizeService;

    @PostMapping("/api/lcplogics/getSelfDirectedPracticeConfigByTitle")
    public ApiReturn<SelfDirectedPracticeConfigEntity> getSelfDirectedPracticeConfigByTitle(@RequestBody GetSelfDirectedPracticeConfigByTitleCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getSelfDirectedPracticeConfigByTitleCustomizeService.getSelfDirectedPracticeConfigByTitle(body.getTitle()));
    } 

}
