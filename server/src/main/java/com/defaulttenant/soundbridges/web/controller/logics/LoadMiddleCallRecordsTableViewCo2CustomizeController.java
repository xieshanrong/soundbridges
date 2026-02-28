package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DBC45D3B0666F6D05DEFF15574102407; 
import com.defaulttenant.soundbridges.service.logics.LoadMiddleCallRecordsTableViewCo2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadMiddleCallRecordsTableViewCo2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadMiddleCallRecordsTableViewCo2CustomizeController {

    @Autowired
    private LoadMiddleCallRecordsTableViewCo2CustomizeService loadMiddleCallRecordsTableViewCo2CustomizeService;

    @PostMapping("/api/lcplogics/loadMiddleCallRecordsTableViewCo2")
    public ApiReturn<AnonymousStructure_DBC45D3B0666F6D05DEFF15574102407> loadMiddleCallRecordsTableViewCo2(@RequestBody LoadMiddleCallRecordsTableViewCo2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadMiddleCallRecordsTableViewCo2CustomizeService.loadMiddleCallRecordsTableViewCo2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
