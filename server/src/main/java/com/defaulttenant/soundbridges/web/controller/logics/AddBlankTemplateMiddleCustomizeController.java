package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfMsgServiceAddBlankStructure; 
import com.defaulttenant.soundbridges.service.logics.AddBlankTemplateMiddleCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AddBlankTemplateMiddleCustomizeController {

    @Autowired
    private AddBlankTemplateMiddleCustomizeService addBlankTemplateMiddleCustomizeService;

    @PostMapping("/api/lcplogics/addBlankTemplateMiddle")
    public ApiReturn<ApiReturnOfMsgServiceAddBlankStructure> addBlankTemplateMiddle() throws Exception {
        return ApiReturn.of(addBlankTemplateMiddleCustomizeService.addBlankTemplateMiddle());
    } 

}
