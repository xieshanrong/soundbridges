package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetLogicMetaByIdCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetLogicMetaByIdCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.domain.entities.LCAPLogicMeta; 

@RestController
public class LCAPGetLogicMetaByIdCustomizeController {

    @Autowired
    private LCAPGetLogicMetaByIdCustomizeService lCAPGetLogicMetaByIdCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetLogicMetaById")
    public ApiReturn<LCAPLogicMeta> lCAPGetLogicMetaById(@RequestBody LCAPGetLogicMetaByIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetLogicMetaByIdCustomizeService.lCAPGetLogicMetaById(body.getId()));
    } 

}
