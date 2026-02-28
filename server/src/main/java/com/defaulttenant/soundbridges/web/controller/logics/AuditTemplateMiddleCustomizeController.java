package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfAuditTemplateStructure; 
import com.defaulttenant.soundbridges.service.logics.AuditTemplateMiddleCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AuditTemplateMiddleCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AuditTemplateMiddleCustomizeController {

    @Autowired
    private AuditTemplateMiddleCustomizeService auditTemplateMiddleCustomizeService;

    @PostMapping("/api/lcplogics/auditTemplateMiddle")
    public ApiReturn<ApiReturnOfAuditTemplateStructure> auditTemplateMiddle(@RequestBody AuditTemplateMiddleCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(auditTemplateMiddleCustomizeService.auditTemplateMiddle(body.getTemplateId()));
    } 

}
