package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetPromptCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetPromptCustomizeControllerDto; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetPromptCustomizeController {

    @Autowired
    private GetPromptCustomizeService getPromptCustomizeService;

    @PostMapping("/api/lcplogics/getPrompt")
    public ApiReturn<List<Map<String, Object>>> getPrompt(@RequestBody GetPromptCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getPromptCustomizeService.getPrompt(body.getType()));
    } 

}
