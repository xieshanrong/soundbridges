package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F7ECA30EA72866094A29423C0C48D123; 
import com.defaulttenant.soundbridges.service.logics.ExportUserManagementTableCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.ExportUserManagementTableCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class ExportUserManagementTableCustomizeController {

    @Autowired
    private ExportUserManagementTableCustomizeService exportUserManagementTableCustomizeService;

    @PostMapping("/api/lcplogics/exportUserManagementTable")
    public ApiReturn<List<AnonymousStructure_F7ECA30EA72866094A29423C0C48D123>> exportUserManagementTable(@RequestBody ExportUserManagementTableCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(exportUserManagementTableCustomizeService.exportUserManagementTable(body.getUserReq()));
    } 

}
