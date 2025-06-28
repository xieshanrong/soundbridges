package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import com.google.common.collect.Lists; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.Auth_library_toolsClearCookieControllerDto; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.domain.ui.Error; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class Auth_library_toolsClearCookieController {

    @Validation(value = { @ValidationRuleGroup(value = "/m/loginComponentCallbackPage/0",rules = { }),@ValidationRuleGroup(value = "/secureGatewayCallbackPage/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/personCenter/0",rules = { })})
    @PostMapping("/api/auth_library_tools/clearCookie")
    public ApiReturn<Object> clearCookie(@RequestBody Auth_library_toolsClearCookieControllerDto body) throws Exception {
        return ApiReturn.of(LogicCallUtils.callWithError(() -> HttpRequestHandler.nasl$$enhance$$clearCookie(body.getCookieName()), false, "", Lists.newArrayList(Error.class)));
    } 

}
