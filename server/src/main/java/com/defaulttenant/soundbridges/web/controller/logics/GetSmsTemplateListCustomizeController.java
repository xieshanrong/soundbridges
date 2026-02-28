package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5917950B63CF550B97A772B20BC20041; 
import com.defaulttenant.soundbridges.service.logics.GetSmsTemplateListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetSmsTemplateListCustomizeController {

    @Autowired
    private GetSmsTemplateListCustomizeService getSmsTemplateListCustomizeService;

    @PostMapping("/api/lcplogics/getSmsTemplateList")
    public ApiReturn<List<AnonymousStructure_5917950B63CF550B97A772B20BC20041>> getSmsTemplateList() throws Exception {
        return ApiReturn.of(getSmsTemplateListCustomizeService.getSmsTemplateList());
    } 

}
