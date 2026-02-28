package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE; 
import com.defaulttenant.soundbridges.service.logics.GetCollectionProgressCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCollectionProgressCustomizeController {

    @Autowired
    private GetCollectionProgressCustomizeService getCollectionProgressCustomizeService;

    @PostMapping("/api/lcplogics/getCollectionProgress")
    public ApiReturn<List<AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE>> getCollectionProgress() throws Exception {
        return ApiReturn.of(getCollectionProgressCustomizeService.getCollectionProgress());
    } 

}
