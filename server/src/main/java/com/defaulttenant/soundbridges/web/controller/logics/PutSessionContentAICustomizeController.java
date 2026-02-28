package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.PutSessionContentAICustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.PutSessionContentAICustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class PutSessionContentAICustomizeController {

    @Autowired
    private PutSessionContentAICustomizeService putSessionContentAICustomizeService;

    @PostMapping("/api/lcplogics/putSessionContentAI")
    public ApiReturn<Boolean> putSessionContentAI(@RequestBody PutSessionContentAICustomizeControllerDto body) throws Exception {
        return ApiReturn.of(putSessionContentAICustomizeService.putSessionContentAI(body.getParam1()));
    } 

}
