package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.ui.Error; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.YycgzjwdYuYinConnectV6ControllerDto; 
import com.google.common.collect.Lists; 
import com.hyzs.wss.WssConnect; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class YycgzjwdYuYinConnectV6Controller {

    @Autowired
    private WssConnect wssConnect;

    @PostMapping("/api/yycgzjwd/yuYinConnectV6")
    public ApiReturn<Object> yuYinConnectV6(@RequestBody YycgzjwdYuYinConnectV6ControllerDto body) throws Exception {
        return ApiReturn.of(LogicCallUtils.callWithError(() -> wssConnect.nasl$$enhance$$yuYinConnectV6(body.getWavBase(), body.getC()), false, "", Lists.newArrayList(Error.class)));
    } 

}
