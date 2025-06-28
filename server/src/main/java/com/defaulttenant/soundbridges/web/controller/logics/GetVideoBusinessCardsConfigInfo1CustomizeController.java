package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsConfigEntity; 
import com.defaulttenant.soundbridges.service.logics.GetVideoBusinessCardsConfigInfo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetVideoBusinessCardsConfigInfo1CustomizeController {

    @Autowired
    private GetVideoBusinessCardsConfigInfo1CustomizeService getVideoBusinessCardsConfigInfo1CustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/tabList/calling/0",rules = { })})
    @PostMapping("/api/lcplogics/getVideoBusinessCardsConfigInfo1")
    public ApiReturn<List<VideoBusinessCardsConfigEntity>> getVideoBusinessCardsConfigInfo1() throws Exception {
        return ApiReturn.of(getVideoBusinessCardsConfigInfo1CustomizeService.getVideoBusinessCardsConfigInfo1());
    } 

}
