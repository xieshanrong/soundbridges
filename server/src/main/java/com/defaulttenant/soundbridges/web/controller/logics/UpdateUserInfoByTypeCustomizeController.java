package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.UpdateUserinfoStructure; 
import com.defaulttenant.soundbridges.service.logics.UpdateUserInfoByTypeCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.UpdateUserInfoByTypeCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class UpdateUserInfoByTypeCustomizeController {

    @Autowired
    private UpdateUserInfoByTypeCustomizeService updateUserInfoByTypeCustomizeService;

    @PostMapping("/api/lcplogics/updateUserInfoByType")
    public ApiReturn<UpdateUserinfoStructure> updateUserInfoByType(@RequestBody UpdateUserInfoByTypeCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(updateUserInfoByTypeCustomizeService.updateUserInfoByType(body.getUserId(), body.getType()));
    } 

}
