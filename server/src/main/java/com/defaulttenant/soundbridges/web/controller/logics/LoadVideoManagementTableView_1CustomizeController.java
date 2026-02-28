package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2F707D3FBE234440A3D2E2631E1E6655; 
import com.defaulttenant.soundbridges.service.logics.LoadVideoManagementTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadVideoManagementTableView_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadVideoManagementTableView_1CustomizeController {

    @Autowired
    private LoadVideoManagementTableView_1CustomizeService loadVideoManagementTableView_1CustomizeService;

    @PostMapping("/api/lcplogics/loadVideoManagementTableView_1")
    public ApiReturn<AnonymousStructure_2F707D3FBE234440A3D2E2631E1E6655> loadVideoManagementTableView_1(@RequestBody LoadVideoManagementTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadVideoManagementTableView_1CustomizeService.loadVideoManagementTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
