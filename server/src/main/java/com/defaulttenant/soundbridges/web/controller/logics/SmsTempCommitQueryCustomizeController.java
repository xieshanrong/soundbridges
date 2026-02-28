package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi.ApiReturnOfTempCommitQueryStructure; 
import com.defaulttenant.soundbridges.service.logics.SmsTempCommitQueryCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.SmsTempCommitQueryCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class SmsTempCommitQueryCustomizeController {

    @Autowired
    private SmsTempCommitQueryCustomizeService smsTempCommitQueryCustomizeService;

    @PostMapping("/api/lcplogics/smsTempCommitQuery")
    public ApiReturn<ApiReturnOfTempCommitQueryStructure> smsTempCommitQuery(@RequestBody SmsTempCommitQueryCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(smsTempCommitQueryCustomizeService.smsTempCommitQuery(body.getTemplateId()));
    } 

}
