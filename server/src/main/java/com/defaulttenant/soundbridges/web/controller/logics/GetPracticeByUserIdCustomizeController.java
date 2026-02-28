package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9005ECF93EE5718CB9242E631086B05B; 
import com.defaulttenant.soundbridges.service.logics.GetPracticeByUserIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetPracticeByUserIdCustomizeController {

    @Autowired
    private GetPracticeByUserIdCustomizeService getPracticeByUserIdCustomizeService;

    @PostMapping("/api/lcplogics/getPracticeByUserId")
    public ApiReturn<List<AnonymousStructure_9005ECF93EE5718CB9242E631086B05B>> getPracticeByUserId() throws Exception {
        return ApiReturn.of(getPracticeByUserIdCustomizeService.getPracticeByUserId());
    } 

}
