package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi.ApiReturnOfTempCommitCommitStructure; 
import com.defaulttenant.soundbridges.service.logics.SmsTempCommitCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.SmsTempCommitCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class SmsTempCommitCustomizeController {

    @Autowired
    private SmsTempCommitCustomizeService smsTempCommitCustomizeService;

    @PostMapping("/api/lcplogics/smsTempCommit")
    public ApiReturn<ApiReturnOfTempCommitCommitStructure> smsTempCommit(@RequestBody SmsTempCommitCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(smsTempCommitCustomizeService.smsTempCommit(body.getTemplateHeadline(), body.getTemplateContent()));
    } 

}
