package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity; 
import com.defaulttenant.soundbridges.service.logics.GetUserModelByIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetUserModelByIdCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetUserModelByIdCustomizeController {

    @Autowired
    private GetUserModelByIdCustomizeService getUserModelByIdCustomizeService;

    @PostMapping("/api/lcplogics/getUserModelById")
    public ApiReturn<List<UserModelSetEntity>> getUserModelById(@RequestBody GetUserModelByIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getUserModelByIdCustomizeService.getUserModelById(body.getUserModel()));
    } 

}
