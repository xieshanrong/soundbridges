package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetUserByUserIdsCustomizeControllerDto; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetUserByUserIdsCustomizeService; 

@RestController
public class LCAPGetUserByUserIdsCustomizeController {

    @Autowired
    private LCAPGetUserByUserIdsCustomizeService lCAPGetUserByUserIdsCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/tabList/textIndex/0",rules = { }),@ValidationRuleGroup(value = "/m/index/textdetail/0",rules = { }),@ValidationRuleGroup(value = "/permissionCenter/roleManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetUserByUserIds")
    public ApiReturn<List<LCAPUser>> lCAPGetUserByUserIds(@RequestBody LCAPGetUserByUserIdsCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetUserByUserIdsCustomizeService.lCAPGetUserByUserIds(body.getUserIds()));
    } 

}
