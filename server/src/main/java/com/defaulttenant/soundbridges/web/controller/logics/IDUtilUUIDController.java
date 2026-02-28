package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.ui.Error; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.fdddf.IDUtil.api.IDUtil; 
import com.google.common.collect.Lists; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class IDUtilUUIDController {

    @PostMapping("/api/IDUtil/UUID")
    public ApiReturn<Object> uUID() throws Exception {
        return ApiReturn.of(LogicCallUtils.callWithError(() -> IDUtil.nasl$$enhance$$UUID(), false, "", Lists.newArrayList(Error.class)));
    } 

}
