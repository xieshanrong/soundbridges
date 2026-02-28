package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1CEBCAE36A07E8DDEE68BD27AE78B2A8; 
import com.defaulttenant.soundbridges.service.logics.GetVideoBusinessCardsConfigInfoCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetVideoBusinessCardsConfigInfoCustomizeController {

    @Autowired
    private GetVideoBusinessCardsConfigInfoCustomizeService getVideoBusinessCardsConfigInfoCustomizeService;

    @PostMapping("/api/lcplogics/getVideoBusinessCardsConfigInfo")
    public ApiReturn<List<AnonymousStructure_1CEBCAE36A07E8DDEE68BD27AE78B2A8>> getVideoBusinessCardsConfigInfo() throws Exception {
        return ApiReturn.of(getVideoBusinessCardsConfigInfoCustomizeService.getVideoBusinessCardsConfigInfo());
    } 

}
