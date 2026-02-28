package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPGetRoleNameListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetRoleNameListCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetRoleNameListCustomizeController {

    @Autowired
    private LCAPGetRoleNameListCustomizeService lCAPGetRoleNameListCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetRoleNameList")
    public ApiReturn<List<String>> lCAPGetRoleNameList(@RequestBody LCAPGetRoleNameListCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetRoleNameListCustomizeService.lCAPGetRoleNameList(body.getRoleName()));
    } 

}
