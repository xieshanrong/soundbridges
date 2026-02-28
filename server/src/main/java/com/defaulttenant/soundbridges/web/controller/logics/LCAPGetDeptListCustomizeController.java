package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetDeptListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetDeptListCustomizeController {

    @Autowired
    private LCAPGetDeptListCustomizeService lCAPGetDeptListCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetDeptList")
    public ApiReturn<List<AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD>> lCAPGetDeptList() throws Exception {
        return ApiReturn.of(lCAPGetDeptListCustomizeService.lCAPGetDeptList());
    } 

}
