package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_77958136444F8791AC740F17B78E0844; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetDeptUsersCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetDeptUsersCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetDeptUsersCustomizeController {

    @Autowired
    private LCAPGetDeptUsersCustomizeService lCAPGetDeptUsersCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetDeptUsers")
    public ApiReturn<AnonymousStructure_77958136444F8791AC740F17B78E0844> lCAPGetDeptUsers(@RequestBody LCAPGetDeptUsersCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetDeptUsersCustomizeService.lCAPGetDeptUsers(body.getDeptId(), body.getPage(), body.getSize()));
    } 

}
