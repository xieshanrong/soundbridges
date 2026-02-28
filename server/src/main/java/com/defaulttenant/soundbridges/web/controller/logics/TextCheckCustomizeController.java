package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.ApiReturnOfTextCheckStructure; 
import com.defaulttenant.soundbridges.service.logics.TextCheckCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.TextCheckCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class TextCheckCustomizeController {

    @Autowired
    private TextCheckCustomizeService textCheckCustomizeService;

    @PostMapping("/api/lcplogics/textCheck")
    public ApiReturn<ApiReturnOfTextCheckStructure> textCheck(@RequestBody TextCheckCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(textCheckCustomizeService.textCheck(body.getContent()));
    } 

}
