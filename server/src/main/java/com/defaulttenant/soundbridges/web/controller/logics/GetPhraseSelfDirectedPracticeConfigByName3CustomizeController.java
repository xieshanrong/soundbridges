package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F41860F27DE2E41501FC2559A39EA308; 
import com.defaulttenant.soundbridges.service.logics.GetPhraseSelfDirectedPracticeConfigByName3CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetPhraseSelfDirectedPracticeConfigByName3CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetPhraseSelfDirectedPracticeConfigByName3CustomizeController {

    @Autowired
    private GetPhraseSelfDirectedPracticeConfigByName3CustomizeService getPhraseSelfDirectedPracticeConfigByName3CustomizeService;

    @PostMapping("/api/lcplogics/getPhraseSelfDirectedPracticeConfigByName3")
    public ApiReturn<AnonymousStructure_F41860F27DE2E41501FC2559A39EA308> getPhraseSelfDirectedPracticeConfigByName3(@RequestBody GetPhraseSelfDirectedPracticeConfigByName3CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getPhraseSelfDirectedPracticeConfigByName3CustomizeService.getPhraseSelfDirectedPracticeConfigByName3(body.getName()));
    } 

}
