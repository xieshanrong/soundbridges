package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DBC8349DF3F2590BACA1660D03CBC633; 
import com.defaulttenant.soundbridges.service.logics.LoadUserEnrollmentPageTableViewCo2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadUserEnrollmentPageTableViewCo2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadUserEnrollmentPageTableViewCo2CustomizeController {

    @Autowired
    private LoadUserEnrollmentPageTableViewCo2CustomizeService loadUserEnrollmentPageTableViewCo2CustomizeService;

    @PostMapping("/api/lcplogics/loadUserEnrollmentPageTableViewCo2")
    public ApiReturn<AnonymousStructure_DBC8349DF3F2590BACA1660D03CBC633> loadUserEnrollmentPageTableViewCo2(@RequestBody LoadUserEnrollmentPageTableViewCo2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadUserEnrollmentPageTableViewCo2CustomizeService.loadUserEnrollmentPageTableViewCo2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getEndTime(), body.getStartTime()));
    } 

}
