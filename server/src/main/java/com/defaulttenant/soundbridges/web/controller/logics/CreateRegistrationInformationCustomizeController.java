package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.RegistrationInfoResultStructure; 
import com.defaulttenant.soundbridges.service.logics.CreateRegistrationInformationCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateRegistrationInformationCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateRegistrationInformationCustomizeController {

    @Autowired
    private CreateRegistrationInformationCustomizeService createRegistrationInformationCustomizeService;

    @PostMapping("/api/lcplogics/createRegistrationInformation")
    public ApiReturn<RegistrationInfoResultStructure> createRegistrationInformation(@RequestBody CreateRegistrationInformationCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createRegistrationInformationCustomizeService.createRegistrationInformation(body.getActivityId(), body.getUserName(), body.getUserPhone(), body.getUserIdNumber(), body.getCode()));
    } 

}
