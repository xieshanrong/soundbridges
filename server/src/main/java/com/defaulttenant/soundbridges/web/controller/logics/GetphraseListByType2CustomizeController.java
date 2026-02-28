package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_39B12C31946D152C84359EF9FC05624D; 
import com.defaulttenant.soundbridges.service.logics.GetphraseListByType2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetphraseListByType2CustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetphraseListByType2CustomizeController {

    @Autowired
    private GetphraseListByType2CustomizeService getphraseListByType2CustomizeService;

    @PostMapping("/api/lcplogics/getphraseListByType2")
    public ApiReturn<List<AnonymousStructure_39B12C31946D152C84359EF9FC05624D>> getphraseListByType2(@RequestBody GetphraseListByType2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getphraseListByType2CustomizeService.getphraseListByType2(body.getType()));
    } 

}
