package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_41E12317B9A3FCF32310C95F53CCD59F; 
import com.defaulttenant.soundbridges.service.logics.GetTemplateurlByCurTempalteIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetTemplateurlByCurTempalteIdCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetTemplateurlByCurTempalteIdCustomizeController {

    @Autowired
    private GetTemplateurlByCurTempalteIdCustomizeService getTemplateurlByCurTempalteIdCustomizeService;

    @PostMapping("/api/lcplogics/getTemplateurlByCurTempalteId")
    public ApiReturn<AnonymousStructure_41E12317B9A3FCF32310C95F53CCD59F> getTemplateurlByCurTempalteId(@RequestBody GetTemplateurlByCurTempalteIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getTemplateurlByCurTempalteIdCustomizeService.getTemplateurlByCurTempalteId(body.getCurTempalteId()));
    } 

}
