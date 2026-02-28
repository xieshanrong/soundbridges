package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.LCAPRowRuleItem; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetRowRuleByDataPermissionIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetRowRuleByDataPermissionIdCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetRowRuleByDataPermissionIdCustomizeController {

    @Autowired
    private LCAPGetRowRuleByDataPermissionIdCustomizeService lCAPGetRowRuleByDataPermissionIdCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetRowRuleByDataPermissionId")
    public ApiReturn<List<LCAPRowRuleItem>> lCAPGetRowRuleByDataPermissionId(@RequestBody LCAPGetRowRuleByDataPermissionIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetRowRuleByDataPermissionIdCustomizeService.lCAPGetRowRuleByDataPermissionId(body.getDataPermissionId()));
    } 

}
