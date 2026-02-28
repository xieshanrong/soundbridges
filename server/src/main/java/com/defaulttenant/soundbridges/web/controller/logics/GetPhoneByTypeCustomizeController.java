package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetPhoneByTypeCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetPhoneByTypeCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetPhoneByTypeCustomizeController {

    @Autowired
    private GetPhoneByTypeCustomizeService getPhoneByTypeCustomizeService;

    @PostMapping("/api/lcplogics/getPhoneByType")
    public ApiReturn<String> getPhoneByType(@RequestBody GetPhoneByTypeCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getPhoneByTypeCustomizeService.getPhoneByType(body.getType()));
    } 

}
