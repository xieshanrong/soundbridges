package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B4C1AFE0D2BADA412923BB3CD9732197; 
import com.defaulttenant.soundbridges.service.logics.LoadCloudDiskManagementTableView_jC_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadCloudDiskManagementTableView_jC_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadCloudDiskManagementTableView_jC_1CustomizeController {

    @Autowired
    private LoadCloudDiskManagementTableView_jC_1CustomizeService loadCloudDiskManagementTableView_jC_1CustomizeService;

    @PostMapping("/api/lcplogics/loadCloudDiskManagementTableView_jC_1")
    public ApiReturn<AnonymousStructure_B4C1AFE0D2BADA412923BB3CD9732197> loadCloudDiskManagementTableView_jC_1(@RequestBody LoadCloudDiskManagementTableView_jC_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadCloudDiskManagementTableView_jC_1CustomizeService.loadCloudDiskManagementTableView_jC_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getPh()));
    } 

}
