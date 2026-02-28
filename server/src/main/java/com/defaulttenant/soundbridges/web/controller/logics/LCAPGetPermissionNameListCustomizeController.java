package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.LCAPGetPermissionNameListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetPermissionNameListCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetPermissionNameListCustomizeController {

    @Autowired
    private LCAPGetPermissionNameListCustomizeService lCAPGetPermissionNameListCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetPermissionNameList")
    public ApiReturn<List<String>> lCAPGetPermissionNameList(@RequestBody LCAPGetPermissionNameListCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetPermissionNameListCustomizeService.lCAPGetPermissionNameList(body.getPermissionName()));
    } 

}
