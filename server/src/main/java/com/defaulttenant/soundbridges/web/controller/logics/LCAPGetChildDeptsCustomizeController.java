package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_3907BED3979E5644F47C01719E0EEE26; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetChildDeptsCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetChildDeptsCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetChildDeptsCustomizeController {

    @Autowired
    private LCAPGetChildDeptsCustomizeService lCAPGetChildDeptsCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetChildDepts")
    public ApiReturn<AnonymousStructure_3907BED3979E5644F47C01719E0EEE26> lCAPGetChildDepts(@RequestBody LCAPGetChildDeptsCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetChildDeptsCustomizeService.lCAPGetChildDepts(body.getDeptId()));
    } 

}
