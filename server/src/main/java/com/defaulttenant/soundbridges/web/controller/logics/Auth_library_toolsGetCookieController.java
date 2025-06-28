package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import com.google.common.collect.Lists; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.domain.ui.Error; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.Auth_library_toolsGetCookieControllerDto; 

@RestController
public class Auth_library_toolsGetCookieController {

    @Validation(value = { @ValidationRuleGroup(value = "/m/login/0",rules = { }),@ValidationRuleGroup(value = "/m/test/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/personCenter/0",rules = { })})
    @PostMapping("/api/auth_library_tools/getCookie")
    public ApiReturn<Object> getCookie(@RequestBody Auth_library_toolsGetCookieControllerDto body) throws Exception {
        return ApiReturn.of(LogicCallUtils.callWithError(() -> HttpRequestHandler.nasl$$enhance$$getCookie(body.getCookieName()), false, "", Lists.newArrayList(Error.class)));
    } 

}
