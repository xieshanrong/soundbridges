package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.QuestionResultMapStructure; 
import com.defaulttenant.soundbridges.service.logics.GetQuestionTypeMapCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetQuestionTypeMapCustomizeController {

    @Autowired
    private GetQuestionTypeMapCustomizeService getQuestionTypeMapCustomizeService;

    @PostMapping("/api/lcplogics/getQuestionTypeMap")
    public ApiReturn<Map<String, QuestionResultMapStructure>> getQuestionTypeMap() throws Exception {
        return ApiReturn.of(getQuestionTypeMapCustomizeService.getQuestionTypeMap());
    } 

}
