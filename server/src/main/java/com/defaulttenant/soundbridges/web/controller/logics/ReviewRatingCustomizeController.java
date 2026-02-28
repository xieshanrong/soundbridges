package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.ReviewRatingRspStructure; 
import com.defaulttenant.soundbridges.service.logics.ReviewRatingCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.ReviewRatingCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class ReviewRatingCustomizeController {

    @Autowired
    private ReviewRatingCustomizeService reviewRatingCustomizeService;

    @PostMapping("/api/lcplogics/reviewRating")
    public ApiReturn<ReviewRatingRspStructure> reviewRating(@RequestBody ReviewRatingCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(reviewRatingCustomizeService.reviewRating(body.getContent(), body.getAudioRspUrl(), body.getText()));
    } 

}
