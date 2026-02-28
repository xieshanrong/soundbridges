package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.RegistrationLoginParamStructure; 
import com.defaulttenant.soundbridges.service.logics.CreateOrUpdateRegistrationLoginCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateOrUpdateRegistrationLoginCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateOrUpdateRegistrationLoginCustomizeController {

    @Autowired
    private CreateOrUpdateRegistrationLoginCustomizeService createOrUpdateRegistrationLoginCustomizeService;

    @PostMapping("/api/lcplogics/createOrUpdateRegistrationLogin")
    public ApiReturn<RegistrationLoginParamStructure> createOrUpdateRegistrationLogin(@RequestBody CreateOrUpdateRegistrationLoginCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createOrUpdateRegistrationLoginCustomizeService.createOrUpdateRegistrationLogin(body.getAddParam()));
    } 

}
