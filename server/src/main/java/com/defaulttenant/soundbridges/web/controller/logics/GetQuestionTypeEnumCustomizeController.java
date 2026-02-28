package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.QuestionResultStructure; 
import com.defaulttenant.soundbridges.service.logics.GetQuestionTypeEnumCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetQuestionTypeEnumCustomizeController {

    @Autowired
    private GetQuestionTypeEnumCustomizeService getQuestionTypeEnumCustomizeService;

    @PostMapping("/api/lcplogics/getQuestionTypeEnum")
    public ApiReturn<Map<String, QuestionResultStructure>> getQuestionTypeEnum() throws Exception {
        return ApiReturn.of(getQuestionTypeEnumCustomizeService.getQuestionTypeEnum());
    } 

}
