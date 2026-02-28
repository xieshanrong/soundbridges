package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.FollowProgressResultsStructure; 
import com.defaulttenant.soundbridges.service.logics.GetFollowUpProgressCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetFollowUpProgressCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetFollowUpProgressCustomizeController {

    @Autowired
    private GetFollowUpProgressCustomizeService getFollowUpProgressCustomizeService;

    @PostMapping("/api/lcplogics/getFollowUpProgress")
    public ApiReturn<FollowProgressResultsStructure> getFollowUpProgress(@RequestBody GetFollowUpProgressCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getFollowUpProgressCustomizeService.getFollowUpProgress(body.getUserId()));
    } 

}
