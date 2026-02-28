package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.service.logics.ReviewInteractionsCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.ReviewInteractionsCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class ReviewInteractionsCustomizeController {

    @Autowired
    private ReviewInteractionsCustomizeService reviewInteractionsCustomizeService;

    @PostMapping("/api/lcplogics/reviewInteractions")
    public ApiReturn<StandardReturnStructure> reviewInteractions(@RequestBody ReviewInteractionsCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(reviewInteractionsCustomizeService.reviewInteractions(body.getId(), body.getContent(), body.getFeedbackType(), body.getReaction()));
    } 

}
