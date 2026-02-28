package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5A0035EB8E39700A7F47F72D31769FEB; 
import com.defaulttenant.soundbridges.service.logics.LoadBlessingRecordsPageTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadBlessingRecordsPageTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadBlessingRecordsPageTableViewCo1CustomizeController {

    @Autowired
    private LoadBlessingRecordsPageTableViewCo1CustomizeService loadBlessingRecordsPageTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadBlessingRecordsPageTableViewCo1")
    public ApiReturn<AnonymousStructure_5A0035EB8E39700A7F47F72D31769FEB> loadBlessingRecordsPageTableViewCo1(@RequestBody LoadBlessingRecordsPageTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadBlessingRecordsPageTableViewCo1CustomizeService.loadBlessingRecordsPageTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
