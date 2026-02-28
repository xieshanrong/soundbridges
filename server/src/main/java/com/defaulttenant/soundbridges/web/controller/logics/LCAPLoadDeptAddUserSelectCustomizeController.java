package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadDeptAddUserSelectCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadDeptAddUserSelectCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPLoadDeptAddUserSelectCustomizeController {

    @Autowired
    private LCAPLoadDeptAddUserSelectCustomizeService lCAPLoadDeptAddUserSelectCustomizeService;

    @PostMapping("/api/lcplogics/LCAPLoadDeptAddUserSelect")
    public ApiReturn<AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E> lCAPLoadDeptAddUserSelect(@RequestBody LCAPLoadDeptAddUserSelectCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadDeptAddUserSelectCustomizeService.lCAPLoadDeptAddUserSelect(body.getPage(), body.getSize(), body.getDeptId(), body.getSearch()));
    } 

}
