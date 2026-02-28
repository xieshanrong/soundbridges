package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.ApiReturnOfQueryUserModelsStructure; 
import com.defaulttenant.soundbridges.service.logics.QueryUserModelsRequestCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.QueryUserModelsRequestCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class QueryUserModelsRequestCustomizeController {

    @Autowired
    private QueryUserModelsRequestCustomizeService queryUserModelsRequestCustomizeService;

    @PostMapping("/api/lcplogics/queryUserModelsRequest")
    public ApiReturn<ApiReturnOfQueryUserModelsStructure> queryUserModelsRequest(@RequestBody QueryUserModelsRequestCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(queryUserModelsRequestCustomizeService.queryUserModelsRequest(body.getPh()));
    } 

}
