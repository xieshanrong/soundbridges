package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B2FF57C319BBA76F3B31802EF848974C; 
import com.defaulttenant.soundbridges.service.logics.LoadUserEnrollmentWhitelistTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadUserEnrollmentWhitelistTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadUserEnrollmentWhitelistTableViewCo1CustomizeController {

    @Autowired
    private LoadUserEnrollmentWhitelistTableViewCo1CustomizeService loadUserEnrollmentWhitelistTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadUserEnrollmentWhitelistTableViewCo1")
    public ApiReturn<AnonymousStructure_B2FF57C319BBA76F3B31802EF848974C> loadUserEnrollmentWhitelistTableViewCo1(@RequestBody LoadUserEnrollmentWhitelistTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadUserEnrollmentWhitelistTableViewCo1CustomizeService.loadUserEnrollmentWhitelistTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
