package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_77958136444F8791AC740F17B78E0844; 
import com.defaulttenant.soundbridges.service.logics.LCAPSearchDeptUsersCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPSearchDeptUsersCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPSearchDeptUsersCustomizeController {

    @Autowired
    private LCAPSearchDeptUsersCustomizeService lCAPSearchDeptUsersCustomizeService;

    @PostMapping("/api/lcplogics/LCAPSearchDeptUsers")
    public ApiReturn<AnonymousStructure_77958136444F8791AC740F17B78E0844> lCAPSearchDeptUsers(@RequestBody LCAPSearchDeptUsersCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPSearchDeptUsersCustomizeService.lCAPSearchDeptUsers(body.getName()));
    } 

}
