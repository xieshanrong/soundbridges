package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.enumeration.BtnShowEnumEnum; 
import com.defaulttenant.soundbridges.service.logics.GetBtnShowCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetBtnShowCustomizeController {

    @Autowired
    private GetBtnShowCustomizeService getBtnShowCustomizeService;

    @PostMapping("/api/lcplogics/getBtnShow")
    public ApiReturn<BtnShowEnumEnum> getBtnShow() throws Exception {
        return ApiReturn.of(getBtnShowCustomizeService.getBtnShow());
    } 

}
