package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.IDaaS.ApiReturnOfGetCertificateSecondPersonStructure; 
import com.defaulttenant.soundbridges.service.logics.PersonalRealNameIDaaSCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.PersonalRealNameIDaaSCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class PersonalRealNameIDaaSCustomizeController {

    @Autowired
    private PersonalRealNameIDaaSCustomizeService personalRealNameIDaaSCustomizeService;

    @PostMapping("/api/lcplogics/personalRealNameIDaaS")
    public ApiReturn<ApiReturnOfGetCertificateSecondPersonStructure> personalRealNameIDaaS(@RequestBody PersonalRealNameIDaaSCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(personalRealNameIDaaSCustomizeService.personalRealNameIDaaS(body.getUserData()));
    } 

}
