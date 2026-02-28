package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfMsgServiceAddBlankStructure; 
import com.defaulttenant.soundbridges.service.logics.AddBlankTemplateCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AddBlankTemplateCustomizeController {

    @Autowired
    private AddBlankTemplateCustomizeService addBlankTemplateCustomizeService;

    @PostMapping("/api/lcplogics/addBlankTemplate")
    public ApiReturn<ApiReturnOfMsgServiceAddBlankStructure> addBlankTemplate() throws Exception {
        return ApiReturn.of(addBlankTemplateCustomizeService.addBlankTemplate());
    } 

}
