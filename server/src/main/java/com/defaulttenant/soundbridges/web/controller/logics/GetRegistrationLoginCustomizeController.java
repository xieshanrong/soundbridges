package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.service.logics.GetRegistrationLoginCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetRegistrationLoginCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetRegistrationLoginCustomizeController {

    @Autowired
    private GetRegistrationLoginCustomizeService getRegistrationLoginCustomizeService;

    @PostMapping("/api/lcplogics/getRegistrationLogin")
    public ApiReturn<UserEnrollmentEntity> getRegistrationLogin(@RequestBody GetRegistrationLoginCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getRegistrationLoginCustomizeService.getRegistrationLogin(body.getActiveId(), body.getId()));
    } 

}
