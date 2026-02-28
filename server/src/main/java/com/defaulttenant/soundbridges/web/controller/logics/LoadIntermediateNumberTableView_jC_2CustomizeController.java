package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F300C0069035C5C8CE3D2A30E4F906CA; 
import com.defaulttenant.soundbridges.service.logics.LoadIntermediateNumberTableView_jC_2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadIntermediateNumberTableView_jC_2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadIntermediateNumberTableView_jC_2CustomizeController {

    @Autowired
    private LoadIntermediateNumberTableView_jC_2CustomizeService loadIntermediateNumberTableView_jC_2CustomizeService;

    @PostMapping("/api/lcplogics/loadIntermediateNumberTableView_jC_2")
    public ApiReturn<AnonymousStructure_F300C0069035C5C8CE3D2A30E4F906CA> loadIntermediateNumberTableView_jC_2(@RequestBody LoadIntermediateNumberTableView_jC_2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadIntermediateNumberTableView_jC_2CustomizeService.loadIntermediateNumberTableView_jC_2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
