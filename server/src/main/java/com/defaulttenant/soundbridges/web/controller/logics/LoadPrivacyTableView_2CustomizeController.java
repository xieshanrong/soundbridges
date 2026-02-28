package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A501752A1C2F645BA7520C74160048B3; 
import com.defaulttenant.soundbridges.service.logics.LoadPrivacyTableView_2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadPrivacyTableView_2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadPrivacyTableView_2CustomizeController {

    @Autowired
    private LoadPrivacyTableView_2CustomizeService loadPrivacyTableView_2CustomizeService;

    @PostMapping("/api/lcplogics/loadPrivacyTableView_2")
    public ApiReturn<AnonymousStructure_A501752A1C2F645BA7520C74160048B3> loadPrivacyTableView_2(@RequestBody LoadPrivacyTableView_2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadPrivacyTableView_2CustomizeService.loadPrivacyTableView_2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
