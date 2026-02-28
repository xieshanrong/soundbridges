package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_869DCF63AE9DA184A3B21B178DB2158F; 
import com.defaulttenant.soundbridges.service.logics.LoadActivityResourceCollectionRecordTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadActivityResourceCollectionRecordTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadActivityResourceCollectionRecordTableViewCo1CustomizeController {

    @Autowired
    private LoadActivityResourceCollectionRecordTableViewCo1CustomizeService loadActivityResourceCollectionRecordTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadActivityResourceCollectionRecordTableViewCo1")
    public ApiReturn<AnonymousStructure_869DCF63AE9DA184A3B21B178DB2158F> loadActivityResourceCollectionRecordTableViewCo1(@RequestBody LoadActivityResourceCollectionRecordTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadActivityResourceCollectionRecordTableViewCo1CustomizeService.loadActivityResourceCollectionRecordTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getEndTime(), body.getStartTime()));
    } 

}
