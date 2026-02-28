package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8000414D9557144657679CBBD917E6FE; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadUserRoleMappingTableViewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadUserRoleMappingTableViewCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPLoadUserRoleMappingTableViewCustomizeController {

    @Autowired
    private LCAPLoadUserRoleMappingTableViewCustomizeService lCAPLoadUserRoleMappingTableViewCustomizeService;

    @PostMapping("/api/lcplogics/LCAPLoadUserRoleMappingTableView")
    public ApiReturn<AnonymousStructure_8000414D9557144657679CBBD917E6FE> lCAPLoadUserRoleMappingTableView(@RequestBody LCAPLoadUserRoleMappingTableViewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadUserRoleMappingTableViewCustomizeService.lCAPLoadUserRoleMappingTableView(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
