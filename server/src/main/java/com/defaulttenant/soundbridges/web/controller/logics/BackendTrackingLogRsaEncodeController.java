package com.defaulttenant.soundbridges.web.controller.logics; 

import com.cola.backendTracking.api.LogApi; 
import com.defaulttenant.soundbridges.domain.ui.Error; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.BackendTrackingLogRsaEncodeControllerDto; 
import com.google.common.collect.Lists; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class BackendTrackingLogRsaEncodeController {

    @Autowired
    private LogApi logApi;

    @PostMapping("/api/backendTracking/logRsaEncode")
    public ApiReturn<Object> logRsaEncode(@RequestBody BackendTrackingLogRsaEncodeControllerDto body) throws Exception {
        return ApiReturn.of(LogicCallUtils.callWithError(() -> logApi.nasl$$enhance$$logRsaEncode(body.getLogParam()), false, "", Lists.newArrayList(Error.class)));
    } 

}
