package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_97E330FC70F47C6131A197960D1A11CE; 
import com.defaulttenant.soundbridges.service.logics.LoadUserManagementTableCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadUserManagementTableCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadUserManagementTableCustomizeController {

    @Autowired
    private LoadUserManagementTableCustomizeService loadUserManagementTableCustomizeService;

    @PostMapping("/api/lcplogics/loadUserManagementTable")
    public ApiReturn<AnonymousStructure_97E330FC70F47C6131A197960D1A11CE> loadUserManagementTable(@RequestBody LoadUserManagementTableCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadUserManagementTableCustomizeService.loadUserManagementTable(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getUserReq()));
    } 

}
