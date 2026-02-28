package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.LCAPColumnRule; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetColumnRuleByDataPermissionIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetColumnRuleByDataPermissionIdCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetColumnRuleByDataPermissionIdCustomizeController {

    @Autowired
    private LCAPGetColumnRuleByDataPermissionIdCustomizeService lCAPGetColumnRuleByDataPermissionIdCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetColumnRuleByDataPermissionId")
    public ApiReturn<List<LCAPColumnRule>> lCAPGetColumnRuleByDataPermissionId(@RequestBody LCAPGetColumnRuleByDataPermissionIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetColumnRuleByDataPermissionIdCustomizeService.lCAPGetColumnRuleByDataPermissionId(body.getDataPermissionId()));
    } 

}
