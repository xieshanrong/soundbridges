package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F; 
import com.defaulttenant.soundbridges.service.logics.GetMaterialExportCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetMaterialExportCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetMaterialExportCustomizeController {

    @Autowired
    private GetMaterialExportCustomizeService getMaterialExportCustomizeService;

    @PostMapping("/api/lcplogics/getMaterialExport")
    public ApiReturn<List<AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F>> getMaterialExport(@RequestBody GetMaterialExportCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getMaterialExportCustomizeService.getMaterialExport(body.getCategoty()));
    } 

}
