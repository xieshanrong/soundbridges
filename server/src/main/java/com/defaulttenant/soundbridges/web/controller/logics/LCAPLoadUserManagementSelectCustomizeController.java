package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadUserManagementSelectCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadUserManagementSelectCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPLoadUserManagementSelectCustomizeController {

    @Autowired
    private LCAPLoadUserManagementSelectCustomizeService lCAPLoadUserManagementSelectCustomizeService;

    @PostMapping("/api/lcplogics/LCAPLoadUserManagementSelect")
    public ApiReturn<AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E> lCAPLoadUserManagementSelect(@RequestBody LCAPLoadUserManagementSelectCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadUserManagementSelectCustomizeService.lCAPLoadUserManagementSelect(body.getPage(), body.getSize(), body.getUserId(), body.getName()));
    } 

}
