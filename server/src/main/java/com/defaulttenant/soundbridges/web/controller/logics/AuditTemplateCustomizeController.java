package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfAuditTemplateStructure; 
import com.defaulttenant.soundbridges.service.logics.AuditTemplateCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AuditTemplateCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AuditTemplateCustomizeController {

    @Autowired
    private AuditTemplateCustomizeService auditTemplateCustomizeService;

    @PostMapping("/api/lcplogics/auditTemplate")
    public ApiReturn<ApiReturnOfAuditTemplateStructure> auditTemplate(@RequestBody AuditTemplateCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(auditTemplateCustomizeService.auditTemplate(body.getTemplateId()));
    } 

}
