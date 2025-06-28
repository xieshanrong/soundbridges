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
public class IDUtilUUIDSimpleController {

    @Validation(value = { @ValidationRuleGroup(value = "/zsjTest/0",rules = { })})
    @PostMapping("/api/IDUtil/UUIDSimple")
    public ApiReturn<Object> uUIDSimple() throws Exception {
        return ApiReturn.of(LogicCallUtils.callWithError(() -> IDUtil.nasl$$enhance$$UUIDSimple(), false, "", Lists.newArrayList(Error.class)));
    } 

}
