package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.RecentlyStructureStructure; 
import com.defaulttenant.soundbridges.service.logics.QueryUserIdTimeCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class QueryUserIdTimeCustomizeController {

    @Autowired
    private QueryUserIdTimeCustomizeService queryUserIdTimeCustomizeService;

    @PostMapping("/api/lcplogics/queryUserIdTime")
    public ApiReturn<RecentlyStructureStructure> queryUserIdTime() throws Exception {
        return ApiReturn.of(queryUserIdTimeCustomizeService.queryUserIdTime());
    } 

}
