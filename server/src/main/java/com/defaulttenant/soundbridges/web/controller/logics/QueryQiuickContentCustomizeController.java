package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3; 
import com.defaulttenant.soundbridges.service.logics.QueryQiuickContentCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.QueryQiuickContentCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class QueryQiuickContentCustomizeController {

    @Autowired
    private QueryQiuickContentCustomizeService queryQiuickContentCustomizeService;

    @PostMapping("/api/lcplogics/queryQiuickContent")
    public ApiReturn<List<AnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3>> queryQiuickContent(@RequestBody QueryQiuickContentCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(queryQiuickContentCustomizeService.queryQiuickContent(body.getCateId()));
    } 

}
