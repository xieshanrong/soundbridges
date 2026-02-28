package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A274036F51034D33F58D463A2F5815E2; 
import com.defaulttenant.soundbridges.service.logics.GetAiPromptsConfigInfoCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetAiPromptsConfigInfoCustomizeController {

    @Autowired
    private GetAiPromptsConfigInfoCustomizeService getAiPromptsConfigInfoCustomizeService;

    @PostMapping("/api/lcplogics/getAiPromptsConfigInfo")
    public ApiReturn<AnonymousStructure_A274036F51034D33F58D463A2F5815E2> getAiPromptsConfigInfo() throws Exception {
        return ApiReturn.of(getAiPromptsConfigInfoCustomizeService.getAiPromptsConfigInfo());
    } 

}
