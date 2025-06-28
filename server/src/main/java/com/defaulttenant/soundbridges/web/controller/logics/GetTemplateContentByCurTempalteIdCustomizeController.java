package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetTemplateContentByCurTempalteIdCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.service.logics.GetTemplateContentByCurTempalteIdCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetTemplateContentByCurTempalteIdCustomizeController {

    @Autowired
    private GetTemplateContentByCurTempalteIdCustomizeService getTemplateContentByCurTempalteIdCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/messagePreview/0",rules = { })})
    @PostMapping("/api/lcplogics/getTemplateContentByCurTempalteId")
    public ApiReturn<String> getTemplateContentByCurTempalteId(@RequestBody GetTemplateContentByCurTempalteIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getTemplateContentByCurTempalteIdCustomizeService.getTemplateContentByCurTempalteId(body.getCurTempalteId()));
    } 

}
