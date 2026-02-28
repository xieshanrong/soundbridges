package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_89E8D52C7646896F05712D22568C9E1A; 
import com.defaulttenant.soundbridges.service.logics.LoadUserEnrollmentFaifurePageTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadUserEnrollmentFaifurePageTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadUserEnrollmentFaifurePageTableViewCo1CustomizeController {

    @Autowired
    private LoadUserEnrollmentFaifurePageTableViewCo1CustomizeService loadUserEnrollmentFaifurePageTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadUserEnrollmentFaifurePageTableViewCo1")
    public ApiReturn<AnonymousStructure_89E8D52C7646896F05712D22568C9E1A> loadUserEnrollmentFaifurePageTableViewCo1(@RequestBody LoadUserEnrollmentFaifurePageTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadUserEnrollmentFaifurePageTableViewCo1CustomizeService.loadUserEnrollmentFaifurePageTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
