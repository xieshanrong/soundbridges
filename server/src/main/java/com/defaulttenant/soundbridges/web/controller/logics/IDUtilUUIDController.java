package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.google.common.collect.Lists; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.fdddf.IDUtil.api.IDUtil; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.domain.ui.Error; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class IDUtilUUIDController {

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/faceToFace/0",rules = { })})
    @PostMapping("/api/IDUtil/UUID")
    public ApiReturn<Object> uUID() throws Exception {
        return ApiReturn.of(LogicCallUtils.callWithError(() -> IDUtil.nasl$$enhance$$UUID(), false, "", Lists.newArrayList(Error.class)));
    } 

}
