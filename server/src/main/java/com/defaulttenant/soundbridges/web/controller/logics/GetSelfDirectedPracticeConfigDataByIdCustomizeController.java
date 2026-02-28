package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.SelfDirectedPracticeConfigPInyinDataStructure; 
import com.defaulttenant.soundbridges.service.logics.GetSelfDirectedPracticeConfigDataByIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetSelfDirectedPracticeConfigDataByIdCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetSelfDirectedPracticeConfigDataByIdCustomizeController {

    @Autowired
    private GetSelfDirectedPracticeConfigDataByIdCustomizeService getSelfDirectedPracticeConfigDataByIdCustomizeService;

    @PostMapping("/api/lcplogics/getSelfDirectedPracticeConfigDataById")
    public ApiReturn<SelfDirectedPracticeConfigPInyinDataStructure> getSelfDirectedPracticeConfigDataById(@RequestBody GetSelfDirectedPracticeConfigDataByIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getSelfDirectedPracticeConfigDataByIdCustomizeService.getSelfDirectedPracticeConfigDataById(body.getId()));
    } 

}
