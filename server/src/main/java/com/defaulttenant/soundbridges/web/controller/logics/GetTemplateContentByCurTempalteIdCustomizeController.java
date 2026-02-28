package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetTemplateContentByCurTempalteIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetTemplateContentByCurTempalteIdCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetTemplateContentByCurTempalteIdCustomizeController {

    @Autowired
    private GetTemplateContentByCurTempalteIdCustomizeService getTemplateContentByCurTempalteIdCustomizeService;

    @PostMapping("/api/lcplogics/getTemplateContentByCurTempalteId")
    public ApiReturn<String> getTemplateContentByCurTempalteId(@RequestBody GetTemplateContentByCurTempalteIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getTemplateContentByCurTempalteIdCustomizeService.getTemplateContentByCurTempalteId(body.getCurTempalteId()));
    } 

}
