package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_3907BED3979E5644F47C01719E0EEE26; 
import com.defaulttenant.soundbridges.service.logics.LCAPSearchDeptsCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPSearchDeptsCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPSearchDeptsCustomizeController {

    @Autowired
    private LCAPSearchDeptsCustomizeService lCAPSearchDeptsCustomizeService;

    @PostMapping("/api/lcplogics/LCAPSearchDepts")
    public ApiReturn<AnonymousStructure_3907BED3979E5644F47C01719E0EEE26> lCAPSearchDepts(@RequestBody LCAPSearchDeptsCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPSearchDeptsCustomizeService.lCAPSearchDepts(body.getName()));
    } 

}
