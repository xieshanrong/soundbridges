package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.ExpirationDateRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.service.logics.QueryExpirationDateCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class QueryExpirationDateController {

    @Autowired
    private QueryExpirationDateCustomizeService queryExpirationDateCustomizeService;

    @PostMapping("/rest/queryExpirationDate")
    public ExpirationDateRspStructure queryExpirationDate(@RequestBody NewCallReqStructure vo) throws Exception {
        return queryExpirationDateCustomizeService.queryExpirationDate(vo);
    } 

}
