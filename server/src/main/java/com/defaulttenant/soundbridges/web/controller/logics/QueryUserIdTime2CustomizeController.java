package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.RecentlyStructureStructure; 
import com.defaulttenant.soundbridges.service.logics.QueryUserIdTime2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class QueryUserIdTime2CustomizeController {

    @Autowired
    private QueryUserIdTime2CustomizeService queryUserIdTime2CustomizeService;

    @PostMapping("/api/lcplogics/queryUserIdTime2")
    public ApiReturn<RecentlyStructureStructure> queryUserIdTime2() throws Exception {
        return ApiReturn.of(queryUserIdTime2CustomizeService.queryUserIdTime2());
    } 

}
