package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.ModelRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.service.logics.QueryPersonalModelCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class QueryPersonalModelController {

    @Autowired
    private QueryPersonalModelCustomizeService queryPersonalModelCustomizeService;

    @PostMapping("/rest/queryPersonalModel")
    public ModelRspStructure queryPersonalModel(@RequestBody NewCallReqStructure vo) throws Exception {
        return queryPersonalModelCustomizeService.queryPersonalModel(vo);
    } 

}
