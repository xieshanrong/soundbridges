package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_77958136444F8791AC740F17B78E0844; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadDeptSetLeaderSelectCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadDeptSetLeaderSelectCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPLoadDeptSetLeaderSelectCustomizeController {

    @Autowired
    private LCAPLoadDeptSetLeaderSelectCustomizeService lCAPLoadDeptSetLeaderSelectCustomizeService;

    @PostMapping("/api/lcplogics/LCAPLoadDeptSetLeaderSelect")
    public ApiReturn<AnonymousStructure_77958136444F8791AC740F17B78E0844> lCAPLoadDeptSetLeaderSelect(@RequestBody LCAPLoadDeptSetLeaderSelectCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadDeptSetLeaderSelectCustomizeService.lCAPLoadDeptSetLeaderSelect(body.getPage(), body.getSize(), body.getDeptId(), body.getFilter()));
    } 

}
