package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.google.common.collect.Lists; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.hyzs.wss.WssConnect; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.YycgzjwdYuYinConnectV6ControllerDto; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.domain.ui.Error; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class YycgzjwdYuYinConnectV6Controller {

    @Autowired
    private WssConnect wssConnect;

    @Validation(value = { @ValidationRuleGroup(value = "/m/yhjtest/0",rules = { }),@ValidationRuleGroup(value = "/m/index/faceToFace/0",rules = { })})
    @PostMapping("/api/yycgzjwd/yuYinConnectV6")
    public ApiReturn<Object> yuYinConnectV6(@RequestBody YycgzjwdYuYinConnectV6ControllerDto body) throws Exception {
        return ApiReturn.of(LogicCallUtils.callWithError(() -> wssConnect.nasl$$enhance$$yuYinConnectV6(body.getWavBase(), body.getC()), false, "", Lists.newArrayList(Error.class)));
    } 

}
