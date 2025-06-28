package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.GetTemplateurlByCurTempalteIdCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetTemplateurlByCurTempalteIdCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetTemplateurlByCurTempalteIdCustomizeController {

    @Autowired
    private GetTemplateurlByCurTempalteIdCustomizeService getTemplateurlByCurTempalteIdCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/videoPreview/0",rules = { })})
    @PostMapping("/api/lcplogics/getTemplateurlByCurTempalteId")
    public ApiReturn<String> getTemplateurlByCurTempalteId(@RequestBody GetTemplateurlByCurTempalteIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getTemplateurlByCurTempalteIdCustomizeService.getTemplateurlByCurTempalteId(body.getCurTempalteId()));
    } 

}
