package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.CurrentUserPhoneStructure; 
import com.defaulttenant.soundbridges.service.logics.GetCurrentUserPhoneCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCurrentUserPhoneCustomizeController {

    @Autowired
    private GetCurrentUserPhoneCustomizeService getCurrentUserPhoneCustomizeService;

    @PostMapping("/api/lcplogics/getCurrentUserPhone")
    public ApiReturn<CurrentUserPhoneStructure> getCurrentUserPhone() throws Exception {
        return ApiReturn.of(getCurrentUserPhoneCustomizeService.getCurrentUserPhone());
    } 

}
