package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F266891DC8422A30BD45487E1507497F; 
import com.defaulttenant.soundbridges.service.logics.LoadActivityResourceAllocationTableViewCo4CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadActivityResourceAllocationTableViewCo4CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadActivityResourceAllocationTableViewCo4CustomizeController {

    @Autowired
    private LoadActivityResourceAllocationTableViewCo4CustomizeService loadActivityResourceAllocationTableViewCo4CustomizeService;

    @PostMapping("/api/lcplogics/loadActivityResourceAllocationTableViewCo4")
    public ApiReturn<AnonymousStructure_F266891DC8422A30BD45487E1507497F> loadActivityResourceAllocationTableViewCo4(@RequestBody LoadActivityResourceAllocationTableViewCo4CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadActivityResourceAllocationTableViewCo4CustomizeService.loadActivityResourceAllocationTableViewCo4(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
