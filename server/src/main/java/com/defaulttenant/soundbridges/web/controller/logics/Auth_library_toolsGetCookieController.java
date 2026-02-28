package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.ui.Error; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.Auth_library_toolsGetCookieControllerDto; 
import com.google.common.collect.Lists; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class Auth_library_toolsGetCookieController {

    @PostMapping("/api/auth_library_tools/getCookie")
    public ApiReturn<Object> getCookie(@RequestBody Auth_library_toolsGetCookieControllerDto body) throws Exception {
        return ApiReturn.of(LogicCallUtils.callWithError(() -> HttpRequestHandler.nasl$$enhance$$getCookie(body.getCookieName()), false, "", Lists.newArrayList(Error.class)));
    } 

}
