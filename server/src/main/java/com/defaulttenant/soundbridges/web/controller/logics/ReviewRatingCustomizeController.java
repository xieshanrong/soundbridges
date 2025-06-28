package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.ReviewRatingRspStructure; 
import com.defaulttenant.soundbridges.service.logics.ReviewRatingCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.ReviewRatingCustomizeControllerDto; 

@RestController
public class ReviewRatingCustomizeController {

    @Autowired
    private ReviewRatingCustomizeService reviewRatingCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/jktest/0",rules = { }),@ValidationRuleGroup(value = "/m/index/practiceAI/0",rules = { })})
    @PostMapping("/api/lcplogics/reviewRating")
    public ApiReturn<ReviewRatingRspStructure> reviewRating(@RequestBody ReviewRatingCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(reviewRatingCustomizeService.reviewRating(body.getContent(), body.getAudioRspUrl(), body.getText()));
    } 

}
