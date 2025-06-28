package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.entities.LCAPEntityMeta; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetEntityMetaByIdCustomizeControllerDto; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetEntityMetaByIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPGetEntityMetaByIdCustomizeController {

    @Autowired
    private LCAPGetEntityMetaByIdCustomizeService lCAPGetEntityMetaByIdCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetEntityMetaById")
    public ApiReturn<LCAPEntityMeta> lCAPGetEntityMetaById(@RequestBody LCAPGetEntityMetaByIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetEntityMetaByIdCustomizeService.lCAPGetEntityMetaById(body.getId()));
    } 

}
