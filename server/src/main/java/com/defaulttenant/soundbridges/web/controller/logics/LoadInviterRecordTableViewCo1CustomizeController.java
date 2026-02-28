package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_3C30D9C75AD78D133DDA019B6CA4F5AB; 
import com.defaulttenant.soundbridges.service.logics.LoadInviterRecordTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadInviterRecordTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadInviterRecordTableViewCo1CustomizeController {

    @Autowired
    private LoadInviterRecordTableViewCo1CustomizeService loadInviterRecordTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadInviterRecordTableViewCo1")
    public ApiReturn<AnonymousStructure_3C30D9C75AD78D133DDA019B6CA4F5AB> loadInviterRecordTableViewCo1(@RequestBody LoadInviterRecordTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadInviterRecordTableViewCo1CustomizeService.loadInviterRecordTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
